package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;

import com.cczn.pms.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.web.bind.annotation.RequestParam;


@Schema(description = "系统配置 - 设备建模-分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class EqpPageReqVo extends PageParam {

  @Schema(
      description = "主键ID",
      example = "1001"
  )
  private Long id;

  @Schema(
      description = "节点ID",
      example = "1001"
  )
  private List<Long> treeId;

  @Schema(
      description = "设备名称",
      example = "A01"
  )
  private String eqpName;

  @Schema(
          description = "设备编码",
          example = "A01"
  )
  private String eqpNumber;

  @Schema(
          description = "运行状态",
          example = "生产/维修/保养"
  )
  private List<String> status;

}
