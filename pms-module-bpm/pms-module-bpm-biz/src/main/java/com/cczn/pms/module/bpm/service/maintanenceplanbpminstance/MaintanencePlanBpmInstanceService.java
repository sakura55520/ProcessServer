package com.cczn.pms.module.bpm.service.maintanenceplanbpminstance;

import java.util.*;
import javax.validation.*;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import com.cczn.pms.framework.common.pojo.PageResult;

/**
 * 保养计划-流程实例关联 Service 接口
 *
 * @author 管理员
 */
public interface MaintanencePlanBpmInstanceService {

    /**
     * 创建保养计划-流程实例关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMaintanencePlanBpmInstance(@Valid MaintanencePlanBpmInstanceCreateReqVO createReqVO);

    /**
     * 更新保养计划-流程实例关联
     *
     * @param updateReqVO 更新信息
     */
    void updateMaintanencePlanBpmInstance(@Valid MaintanencePlanBpmInstanceUpdateReqVO updateReqVO);

    /**
     * 删除保养计划-流程实例关联
     *
     * @param id 编号
     */
    void deleteMaintanencePlanBpmInstance(Long id);

    /**
     * 获得保养计划-流程实例关联
     *
     * @param id 编号
     * @return 保养计划-流程实例关联
     */
    MaintanencePlanBpmInstanceDO getMaintanencePlanBpmInstance(Long id);

    /**
     * 获得保养计划-流程实例关联列表
     *
     * @param ids 编号
     * @return 保养计划-流程实例关联列表
     */
    List<MaintanencePlanBpmInstanceDO> getMaintanencePlanBpmInstanceList(Collection<Long> ids);

    /**
     * 获得保养计划-流程实例关联分页
     *
     * @param pageReqVO 分页查询
     * @return 保养计划-流程实例关联分页
     */
    PageResult<MaintanencePlanBpmInstanceDO> getMaintanencePlanBpmInstancePage(MaintanencePlanBpmInstancePageReqVO pageReqVO);

    /**
     * 获得保养计划-流程实例关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保养计划-流程实例关联列表
     */
    List<MaintanencePlanBpmInstanceDO> getMaintanencePlanBpmInstanceList(MaintanencePlanBpmInstanceExportReqVO exportReqVO);

}
