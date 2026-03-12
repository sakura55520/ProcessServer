package com.cczn.pms.module.bpm.controller.admin.approval.vo;

import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanApprovalVO;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 流程审批创建 Request VO")
@Data
@ToString(callSuper = true)
public class BpmMaintanencePlanApprovalCreateReqVO {
    @NotNull
    private List<MaintanencePlanApprovalVO> list;

    private Long treeNodeBindId;
    private Long processTreeId;

}
