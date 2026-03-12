package com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 流程定义 和设备（腔室）关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BpmProcessDefinitionModuleRelationPageReqVO extends PageParam {

    @Schema(description = "流程定义（flowable）的编号", example = "9488")
    private String processDefinitionId;

    @Schema(description = "流程定义（mysql自增id）的编号", example = "1245")
    private Long processDefinitionExtId;

    @Schema(description = "流程定义 关联的 eqp id", example = "2357")
    private Long eqpId;

    @Schema(description = "流程定义 关联的 eqp name", example = "PMS")
    private String eqpName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
