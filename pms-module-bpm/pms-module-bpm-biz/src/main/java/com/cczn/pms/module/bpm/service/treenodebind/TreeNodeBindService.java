package com.cczn.pms.module.bpm.service.treenodebind;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.controller.admin.treenodebind.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.treenodebind.TreeNodeBindDO;

import java.util.Collection;
import java.util.List;
import javax.validation.Valid;

/**
 * Bpm 流程定义的拓展 Service 接口
 *
 * @author 管理员
 */
public interface TreeNodeBindService {

    /**
     * 创建Bpm 流程定义的拓展
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTreeNodeBind(@Valid TreeNodeBindCreateReqVO createReqVO);

    /**
     * 更新Bpm 流程定义的拓展
     *
     * @param updateReqVO 更新信息
     */
    void updateTreeNodeBind(@Valid TreeNodeBindUpdateReqVO updateReqVO);

    /**
     * 删除Bpm 流程定义的拓展
     *
     * @param id 编号
     */
    void deleteTreeNodeBind(Long id);

    /**
     * 获得Bpm 流程定义的拓展
     *
     * @param id 编号
     * @return Bpm 流程定义的拓展
     */
    TreeNodeBindRespVO getTreeNodeBind(Long id);

    /**
     * 获得Bpm 流程定义的拓展列表
     *
     * @param ids 编号
     * @return Bpm 流程定义的拓展列表
     */
    List<TreeNodeBindRespVO> getTreeNodeBindList(Collection<Long> ids);

    /**
     * 获得Bpm 流程定义的拓展分页
     *
     * @param pageReqVO 分页查询
     * @return Bpm 流程定义的拓展分页
     */
    PageResult<TreeNodeBindRespVO> getTreeNodeBindPage(TreeNodeBindPageReqVO pageReqVO);

    /**
     * 获得Bpm 流程定义的拓展列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return Bpm 流程定义的拓展列表
     */
    List<TreeNodeBindDO> getTreeNodeBindList(TreeNodeBindExportReqVO exportReqVO);

    List<TreeNodeBindDO> getByEqp(Long eqpId, Long processTreeId);

    String migration();
}
