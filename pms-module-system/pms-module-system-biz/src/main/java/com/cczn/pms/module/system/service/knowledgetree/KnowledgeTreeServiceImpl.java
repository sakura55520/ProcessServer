package com.cczn.pms.module.system.service.knowledgetree;

import cn.hutool.core.collection.CollUtil;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeCreateReqVO;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeRespVO;
import com.cczn.pms.module.system.controller.admin.knowledgetree.vo.KnowledgeTreeUpdateReqVO;
import com.cczn.pms.module.system.convert.knowledgetree.KnowledgeTreeConvert;
import com.cczn.pms.module.system.convert.knowledgewarehouse.KnowledgeWarehouseConvert;
import com.cczn.pms.module.system.convert.warehouse.WarehouseConvert;
import com.cczn.pms.module.system.dal.dataobject.knowledgetree.KnowledgeTreeDO;
import com.cczn.pms.module.system.dal.dataobject.knowledgewarehouse.KnowledgeWarehouseDO;
import com.cczn.pms.module.system.dal.mysql.knowledgetree.KnowledgeTreeMapper;
import com.cczn.pms.module.system.dal.mysql.knowledgewarehouse.KnowledgeWarehouseMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.KNOWLEDGE_TREE_NOT_EXISTS;

/**
 * 知识库所属树 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class KnowledgeTreeServiceImpl implements KnowledgeTreeService {

    @Resource
    private KnowledgeTreeMapper knowledgeTreeMapper;

    @Resource
    private KnowledgeWarehouseMapper knowledgeWarehouseMapper;

    @Override
    public Long createKnowledgeTree(KnowledgeTreeCreateReqVO createReqVO) {
        // 插入
        KnowledgeTreeDO knowledgeTree = KnowledgeTreeConvert.INSTANCE.convert(createReqVO);
        knowledgeTreeMapper.insert(knowledgeTree);
        // 返回
        return knowledgeTree.getId();
    }

    @Override
    public void updateKnowledgeTree(KnowledgeTreeUpdateReqVO updateReqVO) {
        // 校验存在
        validateKnowledgeTreeExists(updateReqVO.getId());
        // 更新
        KnowledgeTreeDO updateObj = KnowledgeTreeConvert.INSTANCE.convert(updateReqVO);
        knowledgeTreeMapper.updateById(updateObj);
    }

    @Override
    public void deleteKnowledgeTree(Long id) {
        // 校验存在
        validateKnowledgeTreeExists(id);
        // 删除
        knowledgeTreeMapper.deleteById(id);
    }

    private void validateKnowledgeTreeExists(Long id) {
        if (knowledgeTreeMapper.selectById(id) == null) {
            throw exception(KNOWLEDGE_TREE_NOT_EXISTS);
        }
    }

    @Override
    public List<KnowledgeTreeRespVO> getKnowledgeTree() {
        List<KnowledgeTreeRespVO> res = new ArrayList<>();
        List<KnowledgeTreeDO> knowledgeTreeList = knowledgeTreeMapper.selectList();
        if (CollUtil.isEmpty(knowledgeTreeList)) {
            return res;
        }
        List<KnowledgeTreeRespVO> treeList = KnowledgeTreeConvert.INSTANCE.convertList(knowledgeTreeList);
        // <知识库树id,知识库集合>
        Map<Long, List<KnowledgeWarehouseDO>> treeId_list = knowledgeWarehouseMapper.selectList()
                .stream().collect(Collectors.groupingBy(KnowledgeWarehouseDO::getTreeId));

        List<KnowledgeTreeRespVO> parentTrees = getParentNode(treeList);
        for (KnowledgeTreeRespVO parentNode : parentTrees) {
            KnowledgeTreeRespVO children = getTreeModelChildNode(parentNode, treeList,treeId_list);
            res.add(children);
        }
        return res;
    }

    /**
     * 获取一级父节点
     *
     * @param childrenTrees
     * @return
     */
    private List<KnowledgeTreeRespVO> getParentNode(List<KnowledgeTreeRespVO> childrenTrees) {
        List<KnowledgeTreeRespVO> parentList = new ArrayList<>();

        for (KnowledgeTreeRespVO childrenTree : childrenTrees) {
            if (StringUtils.isEmpty(childrenTree.getParentId()) || childrenTree.getParentId() <= 0) {
                parentList.add(childrenTree);
            }
        }

        return parentList;
    }

    /**
     * 获取子节点
     */
    private KnowledgeTreeRespVO getTreeModelChildNode(
            KnowledgeTreeRespVO parentNode, List<KnowledgeTreeRespVO> childrenTrees,Map<Long, List<KnowledgeWarehouseDO>> treeId_list) {

        List<KnowledgeTreeRespVO> childrenTreeList = new ArrayList<>();
        for (KnowledgeTreeRespVO childrenTree : childrenTrees) {
            if (!StringUtils.isEmpty(childrenTree.getParentId()) && childrenTree.getParentId() != 0 && childrenTree.getParentId().equals(parentNode.getId())) {
                childrenTreeList.add(getTreeModelChildNode(childrenTree, childrenTrees,treeId_list));
            }
        }
        if (!CollectionUtils.isEmpty(childrenTreeList)) {
            parentNode.setChildrenTrees(childrenTreeList);
        }
        parentNode.setWarehouseList(KnowledgeWarehouseConvert.INSTANCE.convertList(treeId_list.get(parentNode.getId())));

        return parentNode;
    }
}
