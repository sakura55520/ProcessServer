package com.cczn.pms.module.bpm.service.treenodebindmodulerelation;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebindmodulerelation.TreeNodeBindModuleRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 流程定义 和设备（腔室）关联 Service 接口
 *
 * @author 管理员
 */
public interface TreeNodeBindModuleRelationService {

    /**
     * 创建流程定义 和设备（腔室）关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTreeNodeBindModuleRelation(@Valid TreeNodeBindModuleRelationCreateReqVO createReqVO);

    /**
     * 更新流程定义 和设备（腔室）关联
     *
     * @param updateReqVO 更新信息
     */
    void updateTreeNodeBindModuleRelation(@Valid TreeNodeBindModuleRelationUpdateReqVO updateReqVO);

    /**
     * 删除流程定义 和设备（腔室）关联
     *
     * @param id 编号
     */
    void deleteTreeNodeBindModuleRelation(Long id);

    /**
     * 获得流程定义 和设备（腔室）关联
     *
     * @param id 编号
     * @return 流程定义 和设备（腔室）关联
     */
    TreeNodeBindModuleRelationDO getTreeNodeBindModuleRelation(Long id);

    /**
     * 获得流程定义 和设备（腔室）关联列表
     *
     * @param ids 编号
     * @return 流程定义 和设备（腔室）关联列表
     */
    List<TreeNodeBindModuleRelationDO> getTreeNodeBindModuleRelationList(Collection<Long> ids);

    /**
     * 获得流程定义 和设备（腔室）关联分页
     *
     * @param pageReqVO 分页查询
     * @return 流程定义 和设备（腔室）关联分页
     */
    PageResult<TreeNodeBindModuleRelationDO> getTreeNodeBindModuleRelationPage(TreeNodeBindModuleRelationPageReqVO pageReqVO);

    /**
     * 获得流程定义 和设备（腔室）关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 流程定义 和设备（腔室）关联列表
     */
    List<TreeNodeBindModuleRelationDO> getTreeNodeBindModuleRelationList(TreeNodeBindModuleRelationExportReqVO exportReqVO);

}
