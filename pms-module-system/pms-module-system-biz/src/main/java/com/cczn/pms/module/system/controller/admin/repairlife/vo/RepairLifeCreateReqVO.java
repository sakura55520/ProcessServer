package com.cczn.pms.module.system.controller.admin.repairlife.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 备件寿命创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairLifeCreateReqVO extends RepairLifeBaseVO {

}
