package com.cczn.pms.module.bpm.api.extra;

import com.cczn.pms.module.bpm.api.extra.dto.BpmRepairDTO;

import java.util.Map;

public interface BpmApi {
    /**
     * 获取出库物料json <维修单记录id。出库物料json>
     * @return
     */
    Map<Long,String> getOutRepairsJson(String key);

    /**
     * 根据维修工单id获取信息
     * @param bpmRepairId
     * @return
     */
    BpmRepairDTO getBpmRepairDTOById(Long bpmRepairId);


    /**
     * 更新模型与设备之间的关联
     * @param eqpId
     * @param newEqpName
     */
    void updateModelEqpRelation(Long eqpId,String newEqpName);


    /**
     * 根据工单id找出库单号
     * @param bpmRepairId
     * @return
     */
    String getOutIdByRepairDTOId(Long bpmRepairId);
}
