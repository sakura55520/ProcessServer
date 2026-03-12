package com.cczn.pms.module.system.controller.admin.eqp.vo.eqpInfo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 工厂设备 Base VO，列表业返回查询
 */
@Data
public class EqpPageItemRespVo extends EqpPageRespVo{

  /**
   * 所在部门
   */
  private EqpPageItemRespVo.Dept dept;

  /**
   * 设备剩余寿命
   */
  private Long life;

  @Schema(description = "部门")
  @Data
  public static class Dept {

    @Schema(
        description = "部门编号",
        requiredMode = Schema.RequiredMode.REQUIRED,
        example = "1"
    )
    private Long id;

    @Schema(
        description = "部门名称",
        requiredMode = Schema.RequiredMode.REQUIRED,
        example = "研发部"
    )
    private String name;

  }

  @Schema(
          description = "设备运行状态(根据状态模板中的定义)",
          requiredMode = Schema.RequiredMode.REQUIRED,
          example = "生产"
  )
  private String reportEqpStatus;

  @Schema(description = "颜色", requiredMode = Schema.RequiredMode.REQUIRED)
  private String color;


}
