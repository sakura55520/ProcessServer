package com.cczn.pms.module.repair.controller.admin.orderallocatedetail.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 备件调拨详情创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderAllocateDetailCreateReqVO extends OrderAllocateDetailBaseVO {

}
