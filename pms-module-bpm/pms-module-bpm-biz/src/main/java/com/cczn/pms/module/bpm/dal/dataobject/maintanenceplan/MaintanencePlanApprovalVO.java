package com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan;

import lombok.Data;

@Data
public class MaintanencePlanApprovalVO extends MaintanencePlanDO{
    // 申请原因
    private String approvalReason;

    // 备注
    private String remark;
}
