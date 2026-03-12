package com.cczn.pms.module.bpm.dal.mysql.otherprocess;

import java.time.LocalDateTime;
import java.util.*;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.otherprocess.OtherProcessDO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.bpm.controller.admin.otherprocess.vo.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 其他流程 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface OtherProcessMapper extends BaseMapperX<OtherProcessDO> {

    default List<OtherProcessDO> selectList(OtherProcessExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OtherProcessDO>()
                .eqIfPresent(OtherProcessDO::getUserId, reqVO.getUserId())
                .eqIfPresent(OtherProcessDO::getType, reqVO.getType())
                .eqIfPresent(OtherProcessDO::getReason, reqVO.getReason())
                .eqIfPresent(OtherProcessDO::getFlowKey, reqVO.getFlowKey())
                .eqIfPresent(OtherProcessDO::getWrapResult, reqVO.getWrapResult())
                .eqIfPresent(OtherProcessDO::getResult, reqVO.getResult())
                .eqIfPresent(OtherProcessDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(OtherProcessDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OtherProcessDO::getFormData, reqVO.getFormData())
                .eqIfPresent(OtherProcessDO::getBpmProcessTreeId, reqVO.getBpmProcessTreeId())
                .eqIfPresent(OtherProcessDO::getDirector, reqVO.getDirector())
                .betweenIfPresent(OtherProcessDO::getEndTime, reqVO.getEndTime())
                .orderByDesc(OtherProcessDO::getId));
    }
    default List<OtherProcessDO> selectByInstance(String instanceId) {
        LambdaQueryWrapperX<OtherProcessDO> wrapper = new LambdaQueryWrapperX<OtherProcessDO>()
                .eqIfPresent(OtherProcessDO::getProcessInstanceId, instanceId);
        return selectList(wrapper);
    }


    default Long selectCount(Integer wrapResult,Set<Long> treeIds){
        MPJLambdaWrapper<OtherProcessDO> wrapper = JoinWrappers.lambda(OtherProcessDO.class)
                .select(OtherProcessDO::getId)
                .distinct()
                .eqIfAbsent(OtherProcessDO::getWrapResult, wrapResult)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceCheckDO::getProcessInstanceId)
                .orderByDesc(BpmDeviceCheckDO::getCreateTime);
        if (CollUtil.isNotEmpty(treeIds)){
            wrapper.in(OtherProcessDO::getBpmProcessTreeId,treeIds);
        }
        return (long)selectJoinList(OtherProcessDO.class,wrapper).size();
    }

    default IPage<OtherProcessDO> selectPage(OtherProcessPageReqVO pageVO,List<Long> factoryEqpIds,Set<Long> treeIds){
        MPJLambdaWrapper<OtherProcessDO> wrapper = JoinWrappers.lambda(OtherProcessDO.class)
                .selectAll(OtherProcessDO.class)
                .distinct()
                .eqIfAbsent(OtherProcessDO::getWrapResult, pageVO.getWrapResult())
                .likeIfAbsent(OtherProcessDO::getReason, pageVO.getReason())
                .eqIfAbsent(OtherProcessDO::getProcessInstanceId, pageVO.getProcessInstanceId())
                .likeIfAbsent(OtherProcessDO::getDirector, pageVO.getDirector())
                .geIfAbsent(BpmDeviceCheckDO::getCreateTime,pageVO.getStartTime())
                .leIfAbsent(BpmDeviceCheckDO::getCreateTime,pageVO.getEndTime())
                .geIfAbsent(BpmDeviceCheckDO::getCreateTime, CollUtil.size(pageVO.getCreateTime()) == 2 ? pageVO.getCreateTime()[0] : null)
                .leIfAbsent(BpmDeviceCheckDO::getCreateTime,CollUtil.size(pageVO.getCreateTime()) == 2 ? pageVO.getCreateTime()[1] : null)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceCheckDO::getProcessInstanceId)
                .orderByDesc(BpmDeviceCheckDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(OtherProcessDO::getEqpId,factoryEqpIds);
        }
        if (CollUtil.isNotEmpty(treeIds)){
            wrapper.in(OtherProcessDO::getBpmProcessTreeId,treeIds);
        }
        return selectJoinPage(new Page<>(pageVO.getPageNo(), pageVO.getPageSize()),OtherProcessDO.class, wrapper);
    }

    @Update("update ACT_HI_TASKINST set START_TIME_ = #{createTime} , END_TIME_= #{endTime} ,DURATION_ = #{duration} where PROC_INST_ID_ = #{processInstanceId}  and NAME_ = #{taskName}")
    void updateActHiTaskInst(@Param("processInstanceId") String processInstanceId, @Param("taskName") String taskName,
                             @Param("createTime") LocalDateTime createTime, @Param("endTime") LocalDateTime endTime,
                             @Param("duration") long duration);
}
