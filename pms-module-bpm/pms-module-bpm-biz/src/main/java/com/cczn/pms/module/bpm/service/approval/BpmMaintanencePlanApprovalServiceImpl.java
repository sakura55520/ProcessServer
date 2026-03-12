package com.cczn.pms.module.bpm.service.approval;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.common.util.json.JsonUtils;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalRespVO;
import com.cczn.pms.module.bpm.convert.approval.BpmMaintanencePlanApprovalConvert;
import com.cczn.pms.module.bpm.convert.maintanenceplanoperate.MaintanencePlanOperateConvert;
import com.cczn.pms.module.bpm.dal.dataobject.approval.BpmMaintanencePlanApprovalDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;
import com.cczn.pms.module.bpm.dal.mysql.approval.BpmMaintanencePlanApprovalMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplan.MaintanencePlanMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanbpminstance.MaintanencePlanBpmInstanceMapper;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanoperate.MaintanencePlanOperateMapper;
import com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanApprovalEnum;
import com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanWrapperEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceResultEnum;
import com.cczn.pms.module.bpm.framework.bpm.core.event.BpmProcessInstanceResultEvent;
import com.cczn.pms.module.bpm.service.bpmdevicemaintanence.BpmDeviceMaintanenceServiceImpl;
import com.cczn.pms.module.bpm.service.bpmutilservice.BpmUtilServiceImpl;
import com.cczn.pms.module.system.dal.dataobject.permission.RoleDO;
import com.cczn.pms.module.system.enums.permission.RoleCodeEnum;
import com.cczn.pms.module.system.service.permission.RoleService;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;

import static com.cczn.pms.framework.common.util.collection.CollectionUtils.convertSet;
import static com.cczn.pms.module.bpm.enums.definition.BpmApprovalEnum.已办;
import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanOperateEnum.*;

/**
 * 流程审批 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class BpmMaintanencePlanApprovalServiceImpl implements BpmMaintanencePlanApprovalService {

    @Resource
    private BpmMaintanencePlanApprovalMapper bpmMaintanencePlanApprovalMapper;

    @Resource
    private RoleService roleService;

    @Resource
    @Lazy
    private BpmUtilServiceImpl bpmUtilService;

    @Resource
    private MaintanencePlanOperateMapper maintanencePlanOperateMapper;

    @Resource
    private MaintanencePlanMapper planMapper;

    @Resource
    private MaintanencePlanBpmInstanceMapper maintanencePlanBpmInstanceMapper;


    @Override
    public Object createApproval(BpmMaintanencePlanApprovalCreateReqVO createReqVO) {
        return null;
    }

    @Override
    public PageResult<BpmMaintanencePlanApprovalRespVO> getAppDeviceApprovalMyPage(Long userId, BpmMaintanencePlanApprovalPageReqVO pageReqVO) {
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 分页数据
        IPage<BpmMaintanencePlanApprovalDO> page;
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = bpmMaintanencePlanApprovalMapper.selectAdminAppPage(pageReqVO, pageReqVO.getWrapResult());
        } else {
            page = bpmMaintanencePlanApprovalMapper.selectAppPage(pageReqVO, pageReqVO.getWrapResult());
        }
        return getMyPage(userId, page, pageReqVO);
    }

    private PageResult<BpmMaintanencePlanApprovalRespVO> getMyPage(Long userId, IPage<BpmMaintanencePlanApprovalDO> page, BpmMaintanencePlanApprovalPageReqVO pageReqVO) {
        PageResult<BpmMaintanencePlanApprovalRespVO> approvalPage;

        approvalPage = BpmMaintanencePlanApprovalConvert.INSTANCE.convertPage2(page);
        approvalPage.getList().forEach(t -> bpmUtilService.fillDefinitionId(t));
        approvalPage.getList().forEach(t -> bpmUtilService.fillTaskUsers(t, t.getProcessInstanceId(), userId));
        approvalPage.getList().forEach(t -> bpmUtilService.fillIssueUser(t, t.getUserId()));
        approvalPage.getList().forEach(this::fillOperate);
        return approvalPage;
    }

    /**
     * 填充本次审批的保养信息
     * @param vo
     */
    private void fillOperate(BpmMaintanencePlanApprovalRespVO vo){
        vo.setPlanList(MaintanencePlanOperateConvert.INSTANCE.convertList(
                maintanencePlanOperateMapper.selectByProcessInstanceId(vo.getProcessInstanceId())));
    }

    @Override
    public void updateFormVariable(String processInstanceId, Map<String, Object> newVariables) {
        List<BpmMaintanencePlanApprovalDO> bpmMaintanencePlanApprovalDOList = bpmMaintanencePlanApprovalMapper.selectByInstance(processInstanceId);
        bpmMaintanencePlanApprovalDOList.forEach(approvalDO -> {
            Map<String, Object> processInstanceVariables = null;
            try {
                processInstanceVariables = JsonUtils.parseObject(approvalDO.getFormData(), HashMap.class);
            } catch (Exception e) {

            }
            if (processInstanceVariables == null) {
                processInstanceVariables = new HashMap<>();
            }
            processInstanceVariables.putAll(newVariables);

//            approvalDO.setFormData(JsonUtils.toJsonString(newVariables));
//            bpmMaintanencePlanApprovalMapper.updateById(approvalDO);
            bpmMaintanencePlanApprovalMapper.update(new LambdaUpdateWrapper<BpmMaintanencePlanApprovalDO>()
                    .eq(BpmMaintanencePlanApprovalDO::getId,approvalDO.getId())
                    .set(BpmMaintanencePlanApprovalDO::getFormData, JsonUtils.toJsonString(newVariables)));
        });
    }

    @Override
    public void updateFinishResult(BpmProcessInstanceResultEvent event) {
        List<BpmMaintanencePlanApprovalDO> bpmMaintanencePlanApprovalDOList = bpmMaintanencePlanApprovalMapper.selectByInstance(event.getId());
        bpmMaintanencePlanApprovalDOList.forEach(approvalDO -> {
//            approvalDO.setResult(event.getResult());
//            approvalDO.setWrapResult(已办.getId());
//            approvalDO.setEndTime(LocalDateTime.now());
//            bpmMaintanencePlanApprovalMapper.updateById(approvalDO);
            bpmMaintanencePlanApprovalMapper.update(new LambdaUpdateWrapper<BpmMaintanencePlanApprovalDO>()
                    .eq(BpmMaintanencePlanApprovalDO::getId,approvalDO.getId())
                    .set(BpmMaintanencePlanApprovalDO::getResult,event.getResult())
                    .set(BpmMaintanencePlanApprovalDO::getWrapResult,已办.getId())
                    .set(BpmMaintanencePlanApprovalDO::getEndTime, LocalDateTime.now()));
            // 获取本次审批的保养计划
            List<MaintanencePlanOperateDO> list = maintanencePlanOperateMapper.selectByProcessInstanceId(approvalDO.getProcessInstanceId());
            for (MaintanencePlanOperateDO operate : list) {
                MaintanencePlanDO planDO = planMapper.selectById(operate.getBpmMaintanencePlanId());
                if (Objects.nonNull(planDO)){
                    // 根据本次的操作以及审批结果 更新保养计划审批值
                    if (Objects.equals(operate.getOperateFlag(),新增.getId())){
                        updateSave(planDO,event.getResult());
                    }else if (Objects.equals(operate.getOperateFlag(),修改.getId())){
                        updateEdit(planDO,event.getResult(),operate);
                    }else if (Objects.equals(operate.getOperateFlag(),删除.getId())){
                        updateDetele(planDO,event.getResult());
                    }
                }
            }
        });

    }

    /**
     * 审批通过，审批状态从1(审批中)变为2(生效中),状态从2(待审批)变为0(未开始)，当前操作字段从0(新增)置 3(无)。
     * 审批不通过，审批状态从1(审批中)变为(草稿),状态保持2(待审批),当前操作字段保持0(新增)
     * @param planDO
     * @param result
     */
    private void updateSave(MaintanencePlanDO planDO, Integer result) {
        if (Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(),result)){
            planDO.setApprovalStatus(BpmMaintanencePlanApprovalEnum.生效中.getId());
            planDO.setStatus(BpmMaintanencePlanWrapperEnum.未开始.getId());
            planDO.setOperateFlag(无.getId());
            // 通过了删除暂存数据 否则继续保留
            maintanencePlanOperateMapper.deleteByPlanIdAndInstanceIdIsNull(planDO.getId());
        }else if (Objects.equals(BpmProcessInstanceResultEnum.REJECT.getResult(),result)){
            planDO.setApprovalStatus(BpmMaintanencePlanApprovalEnum.草稿.getId());
            planDO.setStatus(BpmMaintanencePlanWrapperEnum.待审批.getId());
            planDO.setOperateFlag(新增.getId());
        }
        planMapper.updateById(planDO);
    }

    /**
     * 审批通过，主表数据更新，审批状态置2(生效中)，当前操作字段从1(修改)置 3(无)。
     * 审批不通过，主表保持不变。审批状态置2(生效中)。当前操作字段从1(修改)置 3(无)。
     * @param planDO
     * @param result
     */
    private void updateEdit(MaintanencePlanDO planDO, Integer result,MaintanencePlanOperateDO operateDO) {
        if (Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(),result)){
            planDO.setApprovalStatus(BpmMaintanencePlanApprovalEnum.生效中.getId());
            planDO.setStatus(BpmMaintanencePlanWrapperEnum.未开始.getId());
            planDO.setOperateFlag(无.getId());
            planDO.setType(operateDO.getType());
            planDO.setBelong(operateDO.getBelong());
            planDO.setPlanTime(operateDO.getPlanTime());
            planDO.setScheduleTime(operateDO.getScheduleTime());

        }else if (Objects.equals(BpmProcessInstanceResultEnum.REJECT.getResult(),result)){
            planDO.setApprovalStatus(BpmMaintanencePlanApprovalEnum.生效中.getId());
            planDO.setStatus(BpmMaintanencePlanWrapperEnum.未开始.getId());
            planDO.setOperateFlag(无.getId());
        }
        maintanencePlanOperateMapper.deleteByPlanIdAndInstanceIdIsNull(planDO.getId());
        planMapper.updateById(planDO);
    }


    /**
     * 审批通过，删除主表数据，
     * 审批不通过，主表记录审批状态置0(草稿)，当前操作字段从2(删除)置 3(无)。
     * @param planDO
     * @param result
     */
    private void updateDetele(MaintanencePlanDO planDO, Integer result) {
        if (Objects.equals(BpmProcessInstanceResultEnum.APPROVE.getResult(),result)){
            // 删除
            planMapper.deleteById(planDO.getId());
            // 删除关联
            maintanencePlanBpmInstanceMapper.deleteByMaintanencePlanId(planDO.getId());
        }else if (Objects.equals(BpmProcessInstanceResultEnum.REJECT.getResult(),result)){
            planDO.setApprovalStatus(BpmMaintanencePlanApprovalEnum.生效中.getId());
            planDO.setStatus(BpmMaintanencePlanWrapperEnum.未开始.getId());
            planDO.setOperateFlag(无.getId());
        }
        // 删除快照数据
        maintanencePlanOperateMapper.deleteByPlanIdAndInstanceIdIsNull(planDO.getId());
    }

    @Override
    public PageResult<BpmMaintanencePlanApprovalRespVO> getWebDeviceMaintanenceMyPage(Long userId, BpmMaintanencePlanApprovalPageReqVO pageReqVO) {
        // 根据用户id获取到拥有的角色 转为set数组
        Set<String> roleCodes = convertSet(roleService.getRolesByUserId(userId), RoleDO::getCode);
        // 分页数据
        IPage<BpmMaintanencePlanApprovalDO> page;
        // 如果当前角色标识集合中有超级管理员 不需要userId 查全部
        boolean isAdmin = RoleCodeEnum.isSuperAdmin(roleCodes);
        // 如果是管理员 直接单表查询表单记录
        if (isAdmin) {
            page = bpmMaintanencePlanApprovalMapper.selectAdminWebPage(pageReqVO);
        } else {
            page = bpmMaintanencePlanApprovalMapper.selectWebPage(pageReqVO);
        }
        return getMyPage(userId, page, pageReqVO);
    }

}
