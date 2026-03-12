package com.cczn.pms.module.bpm.controller.admin.treenodebindmodulerelation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 流程定义 和设备（腔室）关联 Excel 导出 Request VO，参数和 TreeNodeBindModuleRelationPageReqVO 是一致的")
@Data
public class TreeNodeBindModuleRelationExportReqVO {

    @Schema(description = "流程定义 关联的 eqp id", example = "29496")
    private Long eqpId;

    @Schema(description = "流程定义 关联的 eqp name", example = "张三")
    private String eqpName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "流程绑定（mysql自增id）的编号", example = "8992")
    private Long treeNodeBindId;

    private Long processTreeId;

    private String flowKey;
}
