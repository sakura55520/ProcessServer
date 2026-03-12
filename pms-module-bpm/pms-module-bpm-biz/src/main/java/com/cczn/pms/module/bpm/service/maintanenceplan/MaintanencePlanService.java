package com.cczn.pms.module.bpm.service.maintanenceplan;

import java.util.*;
import javax.validation.*;

import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanEqpDO;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;

/**
 * 保养计划 Service 接口
 *
 * @author 管理员
 */
public interface MaintanencePlanService {

    /**
     * 创建保养计划
     *
     * @param loginUserId
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMaintanencePlan(Long loginUserId, @Valid MaintanencePlanCreateReqVO createReqVO);

    /**
     * 更新保养计划
     *
     * @param updateReqVO 更新信息
     */
    void updateMaintanencePlan(@Valid MaintanencePlanUpdateReqVO updateReqVO);

    /**
     * 删除保养计划
     *
     * @param id 编号
     */
    void deleteMaintanencePlan(Long id);

    /**
     * 获得保养计划
     *
     * @param id 编号
     * @return 保养计划
     */
    MaintanencePlanEqpDO getMaintanencePlan(Long id);

    /**
     * 获得保养计划列表
     *
     * @param ids 编号
     * @return 保养计划列表
     */
    List<MaintanencePlanDO> getMaintanencePlanList(Collection<Long> ids);

    /**
     * 获得保养计划分页
     *
     * @param pageReqVO 分页查询
     * @return 保养计划分页
     */
    PageResult<MaintanencePlanEqpDO> getMaintanencePlanPage(MaintanencePlanPageReqVO pageReqVO);

    /**
     * 获得保养计划列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保养计划列表
     */
    List<MaintanencePlanExcelVO> getMaintanencePlanList(MaintanencePlanExportReqVO exportReqVO);


    List<String> getMaintanencePlanTypes();

    List<String> getMaintanencePlanBelongs();

    MaintanencePlanImportRespVO importPlanList(Long loginUserId, List<MaintanencePlanExcelVO> list,
                                               Boolean updateSupport);

    Map<String, List<EqpDO>> getEqpsByLocation();

    List<MaintanencePlanExcelTemplateVO> getMaintanencePlanTemplateList();

    Long startMaintanence(Long loginUserId, MaintanencePlanStartReqVO createReqVO);

    Boolean startMaintanencePlanApproval(Long loginUserId, BpmMaintanencePlanApprovalCreateReqVO createReqVO);

    void updateFinishResult(BpmProcessInstanceResultEvent event);

    List<MaintanencePlanEqpDO> getMaintanencePlanTotalList(MaintanencePlanPageReqVO pageVO);

    MaintanencePlanBatchRespVO batchCreateMaintanencePlan(Long loginUserId, MaintanenceBatchCreateReqVO createReqVO);

    MaintanencePlanBatchRespVO batchUpdateMaintanencePlan(Long loginUserId, MaintanenceBatchCreateReqVO updateReqVO);

    List<MaintanencePlanSimpleVO> getMaintanencePlanApprovalList();
}
