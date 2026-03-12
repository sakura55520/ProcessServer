package com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation;

import com.cczn.pms.framework.common.pojo.CommonResult;
import com.cczn.pms.module.bpm.service.processinstanceuserrelation.ProcessInstanceUserRelationService;
import com.cczn.pms.module.system.controller.admin.user.vo.user.UserSimpleRespVO;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static com.cczn.pms.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 流程实例 和 处理人员人员 关联表， 工单关联的所有人 都能看到，无论是已经是审批过还是没有审批过")
@RestController
@RequestMapping("/bpm/relationUser")
@Validated
public class ProcessInstanceUserRelationController {

    @Resource
    private ProcessInstanceUserRelationService processInstanceUserRelationService;


    @GetMapping("/getByInstanceId")
    public CommonResult<List<UserSimpleRespVO>> getUser(@RequestParam("processInstanceId") String processInstanceId) {
        List<UserSimpleRespVO> res = processInstanceUserRelationService.getUser(processInstanceId);
        return success(res);
    }

}
