package com.cczn.pms.module.system.controller.admin.warehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

/**
 * 仓库模型
 */
@Data
public class WarehouseReqVo {

    @Schema(description = "节点名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "节点名称不能为空")
    private String nodeName;

    @Schema(description = "层级名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotNull(message = "层级名称不能为空")
    private String levelName;

    @Schema(description = "上一层级id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18610")
    private Long parentId;

    @Schema(description = "描述", requiredMode = Schema.RequiredMode.REQUIRED, example = "你说的对")
    private String remark;

    // 出库入库调拨标识
    private Integer inOutFlittingFlag;


}
