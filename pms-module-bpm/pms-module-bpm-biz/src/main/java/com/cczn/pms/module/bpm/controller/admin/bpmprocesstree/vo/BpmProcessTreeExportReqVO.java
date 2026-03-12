package com.cczn.pms.module.bpm.controller.admin.bpmprocesstree.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 过程分类树 Excel 导出 Request VO，参数和 BpmProcessTreePageReqVO 是一致的")
@Data
public class BpmProcessTreeExportReqVO {

    @Schema(description = "节点名称", example = "PMS")
    private String name;

    @Schema(description = "父节点id", example = "8460")
    private Long parentId;

    @Schema(description = "显示顺序")
    private Integer sort;

    @Schema(description = "部门状态（0正常 1停用）", example = "2")
    private Byte status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "字典键值")
    private String dictValue;

    @Schema(description = "字典类型", example = "2")
    private String dictType;

}
