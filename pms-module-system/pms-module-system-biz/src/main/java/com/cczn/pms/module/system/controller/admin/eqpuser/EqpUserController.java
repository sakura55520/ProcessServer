package com.cczn.pms.module.system.controller.admin.eqpuser;

import com.cczn.pms.module.system.service.eqpuser.EqpUserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Tag(name = "管理后台 - 设备联系人")
@RestController
@RequestMapping("/system/eqp-user")
@Validated
public class EqpUserController {

    @Resource
    private EqpUserService eqpUserService;


}
