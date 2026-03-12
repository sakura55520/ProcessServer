package com.cczn.pms.module.bpm.convert.bpmutilservice;

import com.cczn.pms.module.bpm.controller.admin.bpmutil.vo.BpmTaskExcelVo;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;

import static com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum.getName;

/**
 * BPM 机器点检工作流 Convert
 *
 * @author 管理员
 */
@Mapper
public interface BpmUtilServiceConvert {

    BpmUtilServiceConvert INSTANCE = Mappers.getMapper(BpmUtilServiceConvert.class);

    default List<BpmTaskExcelVo> convertRepairList(List<BpmDeviceRepairDO> repairDOS) {
        //    private String userName;
        List<BpmTaskExcelVo> excelVos = new ArrayList<>();
        repairDOS.forEach(repairDO -> {
            BpmTaskExcelVo excelVo = new BpmTaskExcelVo();
            excelVo.setFormData(repairDO.getFormData());
            excelVo.setBpmProcessTreeId(repairDO.getBpmProcessTreeId());
            excelVo.setId(repairDO.getId());
            excelVo.setCreateTime(repairDO.getCreateTime());
            excelVo.setUserId(repairDO.getUserId());
            excelVo.setType(repairDO.getType());
            excelVo.setReason(repairDO.getReason());
            excelVo.setProcessInstanceId(repairDO.getProcessInstanceId());
            excelVo.setResult(getName(repairDO.getWrapResult()));
            excelVos.add(excelVo);
        });
        return excelVos;
    }

    default List<BpmTaskExcelVo> convertMaintanenceList(List<BpmDeviceMaintanenceDO> repairDOS) {
        //    private String userName;
        List<BpmTaskExcelVo> excelVos = new ArrayList<>();
        repairDOS.forEach(repairDO -> {
            BpmTaskExcelVo excelVo = new BpmTaskExcelVo();
            excelVo.setFormData(repairDO.getFormData());
            excelVo.setBpmProcessTreeId(repairDO.getBpmProcessTreeId());
            excelVo.setId(repairDO.getId());
            excelVo.setCreateTime(repairDO.getCreateTime());
            excelVo.setUserId(repairDO.getUserId());
            excelVo.setType(repairDO.getType());
            excelVo.setReason(repairDO.getReason());
            excelVo.setProcessInstanceId(repairDO.getProcessInstanceId());
            excelVo.setResult(getName(repairDO.getWrapResult()));
            excelVos.add(excelVo);
        });
        return excelVos;
    }

    default List<BpmTaskExcelVo> convertCheckList(List<BpmDeviceCheckDO> repairDOS) {
        //    private String userName;
        List<BpmTaskExcelVo> excelVos = new ArrayList<>();
        repairDOS.forEach(repairDO -> {
            BpmTaskExcelVo excelVo = new BpmTaskExcelVo();
            excelVo.setFormData(repairDO.getFormData());
            excelVo.setBpmProcessTreeId(repairDO.getBpmProcessTreeId());
            excelVo.setId(repairDO.getId());
            excelVo.setCreateTime(repairDO.getCreateTime());
            excelVo.setUserId(repairDO.getUserId());
            excelVo.setType(repairDO.getType());
            excelVo.setReason(repairDO.getReason());
            excelVo.setProcessInstanceId(repairDO.getProcessInstanceId());
            excelVo.setResult(getName(repairDO.getWrapResult()));
            excelVos.add(excelVo);
        });
        return excelVos;
    }
}
