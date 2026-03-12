package com.cczn.pms.module.system.service.factory;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryChildrenTreesVO;
import com.cczn.pms.module.system.controller.admin.factory.vo.FactoryReqVo;
import com.cczn.pms.module.system.convert.factory.FactoryConvert;
import com.cczn.pms.module.system.dal.dataobject.factory.FactoryDO;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import com.cczn.pms.module.system.dal.mysql.factory.FactoryMapper;
import com.cczn.pms.module.system.service.eqp.EqpService;

import java.text.Collator;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

/**
 * 工厂模型 service 实现类
 */
@Service
@Slf4j
public class FactoryServiceImpl implements FactoryService{

  @Resource
  private FactoryMapper factoryMapper;

  @Autowired
  private EqpService eqpService;

  /**
   * 新增 factory 节点
   * @param factoryReqVo
   * @return
   */
  @Override
  public Long addFactoryNode(FactoryReqVo factoryReqVo){

    FactoryDO factory = FactoryConvert.INSTANCE.convert(factoryReqVo);

    factoryMapper.insert(factory);

    return factory.getId();

  }

  /**
   * 更新工厂节点
   * @param factoryReqVo
   * @return
   */
  @Override
  public Long updateFactoryNode(Long factoryId, FactoryReqVo factoryReqVo){

    FactoryDO factory = FactoryConvert.INSTANCE.convert(factoryReqVo);
    factory.setId(factoryId);

    UpdateWrapper<FactoryDO> updateWrapper = new UpdateWrapper<>();
    updateWrapper.eq("id", factory.getId()); // 设置更新条件，比如根据主键ID进行更新

    factoryMapper.update(factory, updateWrapper);

    return factory.getId();

  }

  /**
   * 删除工厂节点
   * @param factoryId factoryId
   * @return void
   */
  @Override
  public void deleteFactoryNode(Long factoryId){

    //删除工厂
    //factoryMapper.deleteRecord(factoryId);

    //删除整个关联
    List<Long> factoryIds = this.getFactoryTree(factoryId);

    factoryMapper.deleteBatchIds(factoryIds);

  }

  public List<Long> getFactoryTree(Long parentId) {

    List<FactoryDO> factoryDOList = factoryMapper.selectListByIdAndParentId(parentId);

    List<Long> parentIds = new ArrayList<>();

    if (CollectionUtils.isEmpty(factoryDOList)) {
      parentIds.add(parentId);
    } else {
      getParentIds(factoryDOList, parentIds);
    }

    return parentIds.stream().distinct().collect(Collectors.toList());
  }

  private void getParentIds(List<FactoryDO> factoryDOList, List<Long> parentIds) {

    List<Long> ids = factoryDOList.stream().map(FactoryDO::getId).collect(Collectors.toList());
    List<FactoryDO> factoryParentList = factoryMapper.selectListByParentIds(ids);

    if (!CollectionUtils.isEmpty(factoryParentList)) {
      getParentIds(factoryParentList, parentIds);
    }
    parentIds.addAll(ids);

  }

  /**
   * 返回工厂模型实现
   */
  @Override
  public List<FactoryChildrenTreesVO> queryFactoryTreeModel() {

    List<FactoryChildrenTreesVO> treeList = new ArrayList<>();

    List<FactoryDO> factoryList  = factoryMapper.selectList();

    if (CollectionUtils.isEmpty(factoryList)){
      return treeList;
    }

    List<FactoryChildrenTreesVO>  factoryChildrenTreeList = factoryList.stream()
        .map(this::convertToRespVO)
        .collect(Collectors.toList());

    List<FactoryChildrenTreesVO> parentTrees = getParentNode(factoryChildrenTreeList);

    for (FactoryChildrenTreesVO parentNode : parentTrees) {
      FactoryChildrenTreesVO children = getTreeModelChildNode(parentNode, factoryChildrenTreeList);
      treeList.add(children);
    }

    return treeList;
  }

  /**
   * 查询工厂节点所有设备 type 0:eqp节点 1:module节点
   * @param type
   * @return
   */
  public List<FactoryChildrenTreesVO> queryFactoryIncludeEqpTree(int type){

    List<FactoryChildrenTreesVO> treeList = new ArrayList<>();

    //先获取所有工厂节点
    List<FactoryDO> factoryList  = factoryMapper.selectList();

    if (CollectionUtils.isEmpty(factoryList)){
      return treeList;
    }

    List<FactoryChildrenTreesVO> factoryChildren = factoryList.stream()
        .map(this::convertToRespVO)
        .collect(Collectors.toList());


    List<FactoryChildrenTreesVO> eqpTreeTrees = new ArrayList<>();

    if (type >= 1) {
      eqpTreeTrees = eqpService.generateEqpWithModuleTree();
    } else {
      eqpTreeTrees = eqpService.generateEqpTree();
    }

    Collator collator = Collator.getInstance(Locale.CHINA);
    Comparator<String> comparator = collator::compare;

    Map<Long, List<FactoryChildrenTreesVO>> eqpModuleMap = eqpTreeTrees.stream().collect(Collectors.groupingBy(
        FactoryChildrenTreesVO::getParentId));
    for (Map.Entry<Long, List<FactoryChildrenTreesVO>> longListEntry : eqpModuleMap.entrySet()) {
      longListEntry.getValue().sort(Comparator.comparing(FactoryChildrenTreesVO::getName, comparator));
    }

    //先构建工厂层级
    List<FactoryChildrenTreesVO> parentTrees = getParentNode(factoryChildren);

    for (FactoryChildrenTreesVO parentNode : parentTrees) {
      FactoryChildrenTreesVO children = getTreeModelChildNode(parentNode, factoryChildren);
      treeList.add(children);
    }

    //再将eqp 节点关联 工厂层级
    for (FactoryChildrenTreesVO children : treeList) {
      getEqpClientNode(children, eqpModuleMap);
    }

    return treeList;

  }


  /**
   * eqp 关联 工厂节点
   * @param childrenTree
   * @param eqpModuleMap
   */
  private void getEqpClientNode(FactoryChildrenTreesVO childrenTree, Map<Long, List<FactoryChildrenTreesVO>> eqpModuleMap) {
    if (!CollectionUtils.isEmpty(childrenTree.getChildrenTrees())) {
      for (FactoryChildrenTreesVO childrenTree1 : childrenTree.getChildrenTrees()) {
        getEqpClientNode(childrenTree1, eqpModuleMap);
      }
    }

    if (eqpModuleMap.containsKey(childrenTree.getId())) {
      childrenTree.setChildrenTrees(eqpModuleMap.get(childrenTree.getId()));
    }

  }

  /**
   * FactoryDO  convert FactoryChildrenTreesVO
   * @param factoryDO
   * @return
   */
  private FactoryChildrenTreesVO convertToRespVO(FactoryDO factoryDO) {

    FactoryChildrenTreesVO respVO = new FactoryChildrenTreesVO();
    respVO.setId(factoryDO.getId());
    respVO.setNumber(factoryDO.getId().toString());
    respVO.setName(factoryDO.getNodeName());
    respVO.setLevelName(factoryDO.getLevelName());
    respVO.setParentId(factoryDO.getParentId());

    return respVO;
  }

  /**
   * 获取一级父节点
   *
   * @param childrenTrees
   * @return
   */
  private List<FactoryChildrenTreesVO> getParentNode(List<FactoryChildrenTreesVO> childrenTrees) {
    List<FactoryChildrenTreesVO> parentList = new ArrayList<FactoryChildrenTreesVO>();

    for (FactoryChildrenTreesVO childrenTree : childrenTrees) {
      if (StringUtils.isEmpty(childrenTree.getParentId()) || childrenTree.getParentId() <= 0) {
        parentList.add(childrenTree);
      }
    }

    return parentList;
  }


  /**
   * 获取子节点
   */
  private FactoryChildrenTreesVO getTreeModelChildNode(
      FactoryChildrenTreesVO parentNode, List<FactoryChildrenTreesVO> childrenTrees) {

    List<FactoryChildrenTreesVO> childrenTreeList = new ArrayList<>();
    for (FactoryChildrenTreesVO childrenTree : childrenTrees) {
      if (!StringUtils.isEmpty(childrenTree.getParentId()) && childrenTree.getParentId() != 0 && childrenTree.getParentId().equals(parentNode.getId())) {
        childrenTreeList.add(getTreeModelChildNode(childrenTree, childrenTrees));
      }
    }
    if (!CollectionUtils.isEmpty(childrenTreeList)) {
      parentNode.setChildrenTrees(childrenTreeList);
    }

    return parentNode;
  }

}
