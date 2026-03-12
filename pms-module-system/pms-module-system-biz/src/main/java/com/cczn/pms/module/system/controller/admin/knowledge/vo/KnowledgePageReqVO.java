package com.cczn.pms.module.system.controller.admin.knowledge.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.cczn.pms.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

import static com.cczn.pms.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 知识内容分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KnowledgePageReqVO extends PageParam {

    @Schema(description = "知识名", example = "李四")
    private String name;

    @Schema(description = "所属知识库id", example = "31820")
    @NotNull(message = "所属知识库id为空")
    private Long warehouseId;

    @Schema(description = "关键词")
    private String keyWord;

}
