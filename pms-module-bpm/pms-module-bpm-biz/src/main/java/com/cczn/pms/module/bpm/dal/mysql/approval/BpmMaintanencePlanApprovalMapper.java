package com.cczn.pms.module.bpm.dal.mysql.approval;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.approval.vo.BpmMaintanencePlanApprovalPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.approval.BpmMaintanencePlanApprovalDO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 流程审批 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmMaintanencePlanApprovalMapper extends BaseMapperX<BpmMaintanencePlanApprovalDO> {


    default IPage<BpmMaintanencePlanApprovalDO> selectAdminAppPage(BpmMaintanencePlanApprovalPageReqVO reqVO, Integer wrapResult){
        MPJLambdaWrapper<BpmMaintanencePlanApprovalDO> wrapper = getAdminAppMapper(reqVO.getStartTime(),reqVO.getEndTime(),wrapResult);
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }

    default MPJLambdaWrapper<BpmMaintanencePlanApprovalDO> getAdminAppMapper(LocalDateTime startTime, LocalDateTime endTime, Integer wrapResult){
        MPJLambdaWrapper<BpmMaintanencePlanApprovalDO> wrapper = JoinWrappers.lambda(BpmMaintanencePlanApprovalDO.class)
                .selectAll(BpmMaintanencePlanApprovalDO.class)
                .distinct()
                .eqIfAbsent(BpmMaintanencePlanApprovalDO::getWrapResult, wrapResult)
                .geIfAbsent(BpmMaintanencePlanApprovalDO::getCreateTime,startTime)
                .leIfAbsent(BpmMaintanencePlanApprovalDO::getCreateTime,endTime)
                .orderByDesc(BpmMaintanencePlanApprovalDO::getCreateTime);
        return wrapper;
    }

    default IPage<BpmMaintanencePlanApprovalDO> selectAppPage(BpmMaintanencePlanApprovalPageReqVO reqVO, Integer wrapResult){
        MPJLambdaWrapper<BpmMaintanencePlanApprovalDO> wrapper = getAppFilterMapper(reqVO.getStartTime(),reqVO.getEndTime(),wrapResult);
        // 先查出所有id再去查对应记录数据
        Page<BpmMaintanencePlanApprovalDO> result = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), BpmMaintanencePlanApprovalDO.class, wrapper);
        List<Long> ids = result.getRecords().stream().map(BpmMaintanencePlanApprovalDO::getId).collect(Collectors.toList());
        // 反查记录
        if (CollUtil.isNotEmpty(ids)){
            List<BpmMaintanencePlanApprovalDO> records = selectList(new LambdaQueryWrapperX<BpmMaintanencePlanApprovalDO>()
                    .in(BpmMaintanencePlanApprovalDO::getId,ids).orderByDesc(BaseDO::getCreateTime));
            result.setRecords(records);
        }
        return result;
    }

    default MPJLambdaWrapper<BpmMaintanencePlanApprovalDO> getAppFilterMapper(LocalDateTime startTime, LocalDateTime endTime, Integer wrapResult){
        MPJLambdaWrapper<BpmMaintanencePlanApprovalDO> wrapper = JoinWrappers.lambda(BpmMaintanencePlanApprovalDO.class)
                .select(BpmMaintanencePlanApprovalDO::getId)
                .distinct()
                .eqIfAbsent(BpmMaintanencePlanApprovalDO::getWrapResult, wrapResult)
                .geIfAbsent(BpmMaintanencePlanApprovalDO::getCreateTime,startTime)
                .leIfAbsent(BpmMaintanencePlanApprovalDO::getCreateTime,endTime)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmMaintanencePlanApprovalDO::getProcessInstanceId)
                .orderByDesc(BpmMaintanencePlanApprovalDO::getCreateTime);
        return wrapper;
    }

    default List<BpmMaintanencePlanApprovalDO> selectByInstance(String instanceId) {
        LambdaQueryWrapperX<BpmMaintanencePlanApprovalDO> wrapper = new LambdaQueryWrapperX<BpmMaintanencePlanApprovalDO>()
                .eqIfPresent(BpmMaintanencePlanApprovalDO::getProcessInstanceId, instanceId);
        return selectList(wrapper);
    }


    default IPage<BpmMaintanencePlanApprovalDO> selectAdminWebPage(BpmMaintanencePlanApprovalPageReqVO reqVO){
        LambdaQueryWrapperX<BpmMaintanencePlanApprovalDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eqIfPresent(BpmMaintanencePlanApprovalDO::getWrapResult,reqVO.getWrapResult());
        wrapper.orderByDesc(BpmMaintanencePlanApprovalDO::getCreateTime);
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }

    default IPage<BpmMaintanencePlanApprovalDO> selectWebPage(BpmMaintanencePlanApprovalPageReqVO reqVO){
        MPJLambdaWrapper<BpmMaintanencePlanApprovalDO> wrapper = JoinWrappers.lambda(BpmMaintanencePlanApprovalDO.class)
                .select(BpmMaintanencePlanApprovalDO::getId)
                .distinct()
                .eqIfAbsent(BpmMaintanencePlanApprovalDO::getWrapResult, reqVO.getWrapResult())
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmMaintanencePlanApprovalDO::getProcessInstanceId)
                .orderByDesc(BpmMaintanencePlanApprovalDO::getCreateTime);
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }
}
