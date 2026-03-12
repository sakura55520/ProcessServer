package com.cczn.pms.module.system.controller.admin.repair.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RepairInfoVo extends RepairVo{

  @Schema(description = "备件ID")
  private Long id;

}

