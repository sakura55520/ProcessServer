package com.cczn.pms.module.bpm.service.bpmdevicerepair;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.*;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceIdReqVo;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.tasktimeconsume.TaskTimeConsumeDO;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

/**
 * BPM 机器维修工作流 Service 接口
 *
 * @author 管理员
 */
public interface BpmDeviceRepairService {

    /**
     * 创建BPM 机器维修工作流
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    @Transactional(rollbackFor = Exception.class)
    Long createDeviceRepair(Long userId, BpmDeviceRepairCreateReqVO createReqVO);

    /**
     * 更新BPM 机器维修工作流
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceRepair(@Valid BpmDeviceRepairUpdateReqVO updateReqVO);

    void updateRepairResult(Long id, Integer result);

    /**
     * 删除BPM 机器维修工作流
     *
     * @param id 编号
     */
    void deleteDeviceRepair(Long id,Boolean batchFlag);

    /**
     * 获得BPM 机器维修工作流
     *
     * @param id 编号
     * @return BPM 机器维修工作流
     */
    BpmDeviceRepairDO getDeviceRepair(Long id);

    /**
     * 获得BPM 机器维修工作流列表
     *
     * @param ids 编号
     * @return BPM 机器维修工作流列表
     */
    List<BpmDeviceRepairDO> getDeviceRepairList(Collection<Long> ids);

    /**
     * 获得BPM 机器维修工作流分页
     *
     * @param pageReqVO 分页查询
     * @return BPM 机器维修工作流分页
     */
    PageResult<BpmDeviceRepairRespVO> getDeviceRepairPage(BpmDeviceRepairPageReqVO pageReqVO);

    PageResult<BpmDeviceRepairRespVO> getDeviceRepairLedgerPage(BpmDeviceRepairPageReqVO pageReqVO);

    PageResult<BpmDeviceRepairRespVO> getAppDeviceRepairMyPage(Long userId,
                                                               BpmDeviceRepairPageReqVO pageReqVO);


    PageResult<BpmDeviceRepairRespVO> getWebDeviceRepairMyPage(Long userId, BpmDeviceRepairPageReqVO pageReqVO);

    /**
     * 获得BPM 机器维修工作流列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return BPM 机器维修工作流列表
     */
    List<BpmDeviceRepairDO> getDeviceRepairList(BpmDeviceRepairExportReqVO exportReqVO);

    void getDeviceRepairListExport(HttpServletResponse response,
                                   BpmDeviceRepairExportReqVO exportReqVO) throws IOException;


    List<BpmDeviceRepairCountVO> getAppDeviceRepairMyCount(Long loginUserId, BpmDeviceIdReqVo pageVO);

    /**
     * 设置工单包装层结果，设置已完成
     *
     * @param event
     */
    void updateFinishResult(BpmProcessInstanceResultEvent event);

    void updateFormVariable(String processInstanceId,
                            Map<String, Object> newVariables);

    /**
     * 设置工单包装层状态，设置已接单
     *
     * @param taskId
     */
    void updateTakeWrapResult(String taskId,String processInstanceId);


    List<BpmDeviceRepairCountVO> getWebDeviceRepairMyListCount(Long loginUserId, Long processTreeId,Boolean displayFlag);


    void backTakeWrapResult(String processInstanceId);

    void assignTakeWrapResult(TaskEntity entity);

    /**
     * 查询所有已完成的设备维修单信息
     * @return
     */
    List<BpmDeviceRepairEqpIdVO > completedRepair(Long treeId,Long eqpId);

    // 填充报修人
    @DataPermission(enable = false)
    void fillRepairUser(List<BpmDeviceRepairRespVO> list);

    BpmDeviceRepairTableRespVO getDeviceRepairLedgerPageNew(BpmDeviceRepairPageReqVO pageVO);

    /**
     * 获取设备使用的备件及寿命
     * @param eqpId
     * @param pageNo
     * @param pageSize
     * @return
     */
    PageResult<RepairLifeRespVO> repairLife(Long eqpId,Integer pageNo,Integer pageSize);

    void updateDirectorByInstanceId(String processInstanceId);

    void insertTaskTimeCost(String id);

    Boolean updateDisplay(List<Long> ids, Boolean displayFlag);

    Boolean dataTrans();

    void changeStatusByPosition(String processInstanceId,String position);

    void changeStatus(String processInstanceId,String logic);

    PageResult<BpmRepairSimpleRespVO> getPageOuter(BpmDeviceRepairPageReqVO pageVO);

    Boolean getByRelationId(String processInstanceId);

    AutoDataDto autoData(String processInstanceId);

    List<TaskTimeConsumeDO> getTaskTime(Long id);

    Boolean updateTime(List<TaskTimeConsumeDO> list);

    List<String> getErrorTypeList();
}
