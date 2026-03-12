package com.cczn.pms.module.bpm.service.maintanenceplanoperate;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 保养计划历史操作 Service 接口
 *
 * @author 管理员
 */
public interface MaintanencePlanOperateService {

    /**
     * 创建保养计划历史操作
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMaintanencePlanOperate(@Valid MaintanencePlanOperateCreateReqVO createReqVO);

    /**
     * 更新保养计划历史操作
     *
     * @param updateReqVO 更新信息
     */
    void updateMaintanencePlanOperate(@Valid MaintanencePlanOperateUpdateReqVO updateReqVO);

    /**
     * 删除保养计划历史操作
     *
     * @param id 编号
     */
    void deleteMaintanencePlanOperate(Long id);

    /**
     * 获得保养计划历史操作
     *
     * @param id 编号
     * @return 保养计划历史操作
     */
    MaintanencePlanOperateDO getMaintanencePlanOperate(Long id);

    /**
     * 获得保养计划历史操作列表
     *
     * @param ids 编号
     * @return 保养计划历史操作列表
     */
    List<MaintanencePlanOperateDO> getMaintanencePlanOperateList(Collection<Long> ids);

    /**
     * 获得保养计划历史操作分页
     *
     * @param pageReqVO 分页查询
     * @return 保养计划历史操作分页
     */
    PageResult<MaintanencePlanOperateDO> getMaintanencePlanOperatePage(MaintanencePlanOperatePageReqVO pageReqVO);

    /**
     * 获得保养计划历史操作列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保养计划历史操作列表
     */
    List<MaintanencePlanOperateDO> getMaintanencePlanOperateList(MaintanencePlanOperateExportReqVO exportReqVO);

}
