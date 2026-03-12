package com.cczn.pms.module.repair.controller.admin.inventoryalrt.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.cczn.pms.framework.mybatis.core.type.LongListTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 备件库存预警 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class InventoryAlrtBaseVO {

    @Schema(description = "备件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24079")
    @NotNull(message = "备件id不能为空")
    private Long repairId;

    @Schema(description = "备件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    private String repairName;

    @Schema(description = "备件编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "备件编码不能为空")
    private String repairNumber;

    @Schema(description = "备件 规格型号")
    private String repairModel;

    @Schema(description = "选择仓库", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "选择仓库不能为空")
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> treeIds;

    @Schema(description = "库存预警值")
    private Integer alertValue;

    @Schema(description = "事件通知方式key", example = "delay_maintanence_notice")
    private String messageKey;

}
