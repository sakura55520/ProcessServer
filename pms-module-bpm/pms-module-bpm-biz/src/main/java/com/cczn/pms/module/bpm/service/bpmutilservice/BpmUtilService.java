package com.cczn.pms.module.bpm.service.bpmutilservice;

import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;
import com.cczn.pms.module.bpm.api.formdata.FormColumnConfig;
import com.cczn.pms.module.bpm.api.status.EqpStatusConfig;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmDeviceUtilBaseRespVo;
import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmTaskExcelVo;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.devicecheckformextra.DeviceCheckFormExtraDO;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsLedgerEnum;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletResponse;

/**
 * BPM 机器点检工作流 Service 接口
 *
 * @author 管理员
 */
public interface BpmUtilService {

    List<FormColumnConfig> getAllAlias(String processKey);

    List<EqpStatusConfig> getAllStatusConfig();

    void exportInstanceToZip(String processKey, HttpServletResponse response, String uuid,
                             BpmPmsLedgerEnum ledgerEnum,
                             List<BpmTaskExcelVo> excelVos, List<BpmTaskRespVO> tasks) throws IOException;

    @DataPermission(enable = false)
    void fillUser(List<BpmTaskExcelVo> vos);

    @DataPermission(enable = false)
    void exportTask(String PROCESS_KEY, BpmPmsLedgerEnum ledgerEnumType,HttpServletResponse response, String uuid,
                    List<BpmTaskExcelVo> processInstanceId) throws IOException;



    @DataPermission(enable = false)
    void newNotificationMessage(String processInstanceId,
                                List<BpmDeviceRepairModuleRelationDO> eqps,
                                Integer taskStatus,boolean sendFlag);

    Set<Long> getUserIds(String processInstanceId);

    String getFlowKey(Long eqpId, Long processTreeId);

    void fillIssueUser(BpmDeviceUtilBaseRespVo vo, Long userId);

    void fillTaskUsers(BpmDeviceUtilBaseRespVo vo, String processInstanceId, Long userId);

    void fillDefinitionId(BpmDeviceUtilBaseRespVo vo);

    @DataPermission(enable = false)
    Set<String> getJiedanKeys();

    @DataPermission(enable = false)
    Map<String, String> getRepairTableKey();

    @DataPermission(enable = false)
    Map<String,Set<Long>> getDirectorsKeys();

    /**
     * 获取维修清洗数据
     * @param repairDOId
     * @param column_mapKeyValJson
     * @return
     */
    void setRepairTableData(BpmDeviceUtilBaseRespVo vo,Long repairDOId,Map<String, String> column_mapKeyValJson );


    void updateFormExt(String instanceId);

}
