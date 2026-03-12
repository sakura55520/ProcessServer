package com.cczn.pms.module.bpm.controller.admin.bpmutil.vo;

import cn.hutool.core.util.StrUtil;
import com.cczn.pms.module.bpm.controller.admin.task.vo.task.BpmTaskRespVO;
import com.cczn.pms.module.system.controller.admin.user.vo.user.UserSimpleRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.validation.constraints.NotNull;

/**
 * @author qiukeren
 */
@Data
@ToString(callSuper = true)
public class BpmDeviceUtilBaseRespVo {

    @Schema(
            description = "流程实例的编号",
            example = "8368"
    )
    private String processInstanceId;

    @Schema(
            description = "流程实例的编号",
            example = "8368"
    )
    private String processDefinitionId;

    @Schema(
            description = "触发人",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "10293"
    )
    private Long userId;

    @Schema(
            description = "维修原因",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "不喜欢"
    )
    private String reason;

    @Schema(
            description = "维修结果",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer result;

    @Schema(
            description = "维修类型",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "2"
    )
    @NotNull(message = "维修类型不能为空")
    private String type;

    @Schema(
            description = "表单数据",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "表单数据不能为空")
    private String formData;

    /**
     * 该字段非客户端上传，需要自己补全
     */
    @Schema(
            description = "设备模型树的编号",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "29729"
    )
    private Long processTreeId;

    @Schema(
            description = "业务层的结果",
            example = "29729"
    )
    private Integer wrapResult;

    @Schema(description = "提单人")
    private UserSimpleRespVO issueUser;

    @Schema(description = "接单人")
    private UserSimpleRespVO acceptUser;

    @Schema(description = "责任人")
    private String directors;

    @Schema(description = "审批流的关联的任务")
    private List<BpmTaskRespVO> tasks;

    @Schema(description = "审批流的关联的可转单人员")
    private List<UserSimpleRespVO> alterUsers;

    @Schema(description = "（客户端）是否可通过")
    private Boolean canApprove;

    @Schema(description = "（客户端）是否可拒绝")
    private Boolean canReject;

    @Schema(description = "（客户端）是否可指派")
    private Boolean canDelegate;

    @Schema(description = "（客户端）是否可保存动态表单，传给前端做权限控制")
    private Boolean canSaveForm;

    @Schema(
            description = "表单清洗数据(空map兜底)",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Map<String,Object> tableData = new HashMap<>();

    @Schema(description = "工单结束时间")
    private LocalDateTime endTime;

    @Schema(description = "管理员标识")
    private Boolean adminFlag;

    @Schema(description = "展示标识")
    private Boolean displayFlag;

    @Schema(description = "修改时间标识")
    private Boolean updateTimeFlag;

    @Schema(
            description = "撤回原因",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String withdrawReason;

    @Schema(description = "责任人")
    private String director;

    public String getDirectors(){
        return StrUtil.isNotBlank(this.directors) ? this.directors : this.director;
    }
}
