package com.cczn.pms.module.system.service.warehouse;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;

import com.cczn.pms.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.system.api.warehouse.DTO.WarehouseDTO;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseChildrenTreesVO;
import com.cczn.pms.module.system.controller.admin.warehouse.vo.WarehouseReqVo;
import com.cczn.pms.module.system.convert.warehouse.WarehouseConvert;
import com.cczn.pms.module.system.dal.dataobject.warehouse.WarehouseDO;
import com.cczn.pms.module.system.dal.mysql.warehouse.WarehouseMapper;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
@Slf4j
public class WarehouseServiceImpl implements WarehouseService{

  @Resource
  private WarehouseMapper warehouseMapper;

  @Override
  public Long addWarehouseNode(WarehouseReqVo warehouseReqVo){
    WarehouseDO warehouseDO = WarehouseConvert.INSTANCE.convert(warehouseReqVo);
    warehouseMapper.insert(warehouseDO);

    return warehouseDO.getId();
  }

  @Override
  public Long updateWarehouseNode(Long id, WarehouseReqVo warehouseReqVo){

    validateExists(id);

    WarehouseDO warehouseDO = WarehouseConvert.INSTANCE.convert(warehouseReqVo);
    warehouseDO.setId(id);
    warehouseMapper.updateById(warehouseDO);

    return warehouseDO.getId();

  }

  @Override
  public void deleteWarehouseNode(Long warehouseId){

    //校验
    validateExists(warehouseId);

    //删除整个关联
    List<Long> wareIds = this.getWarehouseTree(warehouseId);
    warehouseMapper.deleteBatchIds(wareIds);

    //warehouseMapper.deleteRecord(warehouseId);

  }

  @Override
  public List<Long> getWarehouseTree(Long parentId) {

    List<WarehouseDO> warehouseDOList = warehouseMapper.selectListByIdAndParentId(parentId);

    List<Long> parentIds = new ArrayList<>();

    if (CollectionUtils.isEmpty(warehouseDOList)) {
      parentIds.add(parentId);
    } else {
      getParentIds(warehouseDOList, parentIds);
    }

    return parentIds.stream().distinct().collect(Collectors.toList());
  }

  private void getParentIds(List<WarehouseDO> warehouseDOList, List<Long> parentIds) {

    List<Long> ids = warehouseDOList.stream().map(WarehouseDO::getId).collect(Collectors.toList());
    List<WarehouseDO> eqpinfoTreesList = warehouseMapper.selectListByParentIds(ids);

    if (!CollectionUtils.isEmpty(eqpinfoTreesList)) {
      getParentIds(eqpinfoTreesList, parentIds);
    }
    parentIds.addAll(ids);

  }


  /**
   * 仓库节点实现类
   * @return
   */
  @Override
  public List<WarehouseChildrenTreesVO> queryWarehouseTree(){

    List<WarehouseChildrenTreesVO> treeList = new ArrayList<>();

    List<WarehouseDO> warehouseDOList = warehouseMapper.selectList();

    if (CollectionUtils.isEmpty(warehouseDOList)){
      return treeList;
    }

    List<WarehouseChildrenTreesVO> warehouseChildrenTreeList = warehouseDOList.stream()
        .map(this::convertToChildrenVO)
        .collect(Collectors.toList());

    List<WarehouseChildrenTreesVO> parentTrees = getParentNode(warehouseChildrenTreeList);

    for (WarehouseChildrenTreesVO parentNode : parentTrees) {
      WarehouseChildrenTreesVO children = getTreeModelChildNode(parentNode, warehouseChildrenTreeList);
      treeList.add(children);
    }

    return treeList;
  }

  /**
   * 获取一级父节点
   *
   * @param childrenTrees
   * @return
   */
  private List<WarehouseChildrenTreesVO> getParentNode(List<WarehouseChildrenTreesVO> childrenTrees) {
    List<WarehouseChildrenTreesVO> parentList = new ArrayList<WarehouseChildrenTreesVO>();

    for (WarehouseChildrenTreesVO childrenTree : childrenTrees) {
      if (StringUtils.isEmpty(childrenTree.getParentId()) || childrenTree.getParentId() <= 0) {
        parentList.add(childrenTree);
      }
    }

    return parentList;
  }


  /**
   * 获取子节点
   */
  private WarehouseChildrenTreesVO getTreeModelChildNode(WarehouseChildrenTreesVO parentNode, List<WarehouseChildrenTreesVO> childrenTrees) {

    List<WarehouseChildrenTreesVO> childrenTreeList = new ArrayList<>();
    for (WarehouseChildrenTreesVO childrenTree : childrenTrees) {
      if (!StringUtils.isEmpty(childrenTree.getParentId()) && childrenTree.getParentId() != 0 && childrenTree.getParentId().equals(parentNode.getId())) {
        childrenTreeList.add(getTreeModelChildNode(childrenTree, childrenTrees));
      }
    }
    if (!CollectionUtils.isEmpty(childrenTreeList)) {
      parentNode.setChildrenTrees(childrenTreeList);
    }

    return parentNode;
  }

  /**
   * FactoryDO  convert
   * @param
   * @return
   */
  private WarehouseChildrenTreesVO convertToChildrenVO(WarehouseDO warehouseDO) {

    WarehouseChildrenTreesVO respVO = new WarehouseChildrenTreesVO();
    respVO.setId(warehouseDO.getId());
    respVO.setNumber(warehouseDO.getId().toString());
    respVO.setName(warehouseDO.getNodeName());
    respVO.setLevelName(warehouseDO.getLevelName());
    respVO.setParentId(warehouseDO.getParentId());
    respVO.setInOutFlittingFlag(warehouseDO.getInOutFlittingFlag());

    return respVO;
  }

  public void validateExists(Long warehouseId){

    if (warehouseId <= 0 || warehouseMapper.selectById(warehouseId) == null){
      throw exception(GlobalErrorCodeConstants.BAD_REQUEST);
    }
  }

  @Override
  public WarehouseDTO queryDTOById(Long id){

    WarehouseDO warehouseDO = warehouseMapper.selectById(id);
    if (warehouseDO == null){
      return new WarehouseDTO();
    }

    WarehouseDTO warehouseDTO = WarehouseConvert.INSTANCE.convertDTO(warehouseDO);
    return warehouseDTO;
  }

  @Override
  public WarehouseDTO queryNcDTO() {
    // 获取nc仓
    Optional<WarehouseDO> ncFlag = warehouseMapper.selectList(
            new LambdaQueryWrapperX<WarehouseDO>()
                    .like(WarehouseDO::getNodeName, "nc")
                    .or()
                    .like(WarehouseDO::getNodeName, "NC")
                    .or()
                    .like(WarehouseDO::getNodeName,"Nc")).stream().findFirst();
    // 如果pms的nc仓结构不存在 返回
    if (!ncFlag.isPresent()) {
      return null;
    }
    return WarehouseConvert.INSTANCE.convertDTO(ncFlag.get());
  }

  @Override
  public List<WarehouseDTO> selectList() {
    List<WarehouseDO> warehouseList = warehouseMapper.selectList();
    if (warehouseList.isEmpty()){
      return Collections.emptyList();
    }
    List<WarehouseDTO> list = new ArrayList<>();
    for (WarehouseDO warehouseDO : warehouseList) {
      WarehouseDTO warehouseDTO = WarehouseConvert.INSTANCE.convertDTO(warehouseDO);
      list.add(warehouseDTO);
    }

    return list;
  }
}
