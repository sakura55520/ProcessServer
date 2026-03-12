package com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 备件调拨详情 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OrderAllocateDetailBaseVO {

    @Schema(description = "调拨id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20869")
    @NotNull(message = "调拨id不能为空")
    private Long repairOrderAllocateId;

    @Schema(description = "system_repair表ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12251")
    @NotNull(message = "system_repair表ID不能为空")
    private Long repairId;

    @Schema(description = "配件编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "配件编号不能为空")
    private String repairNumber;

    @Schema(description = "配件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotNull(message = "配件名称不能为空")
    private String repairName;

    @Schema(description = "备件型号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "备件型号不能为空")
    private String repairModel;

    @Schema(description = "调拨数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调拨数量不能为空")
    private Integer quantity;

}
