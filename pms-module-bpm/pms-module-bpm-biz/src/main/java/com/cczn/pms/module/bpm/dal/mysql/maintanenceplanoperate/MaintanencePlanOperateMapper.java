package com.cczn.pms.module.bpm.dal.mysql.maintanenceplanoperate;

import java.util.*;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.MaintanencePlanPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 保养计划历史操作 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface MaintanencePlanOperateMapper extends BaseMapperX<MaintanencePlanOperateDO> {

    default PageResult<MaintanencePlanOperateDO> selectPage(MaintanencePlanOperatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaintanencePlanOperateDO>()
                .eqIfPresent(MaintanencePlanOperateDO::getBpmMaintanencePlanId, reqVO.getBpmMaintanencePlanId())
                .eqIfPresent(MaintanencePlanOperateDO::getType, reqVO.getType())
                .eqIfPresent(MaintanencePlanOperateDO::getBelong, reqVO.getBelong())
                .betweenIfPresent(MaintanencePlanOperateDO::getPlanTime, reqVO.getPlanTime())
                .betweenIfPresent(MaintanencePlanOperateDO::getScheduleTime, reqVO.getScheduleTime())
                .eqIfPresent(MaintanencePlanOperateDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(MaintanencePlanOperateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MaintanencePlanOperateDO::getId));
    }

    default List<MaintanencePlanOperateDO> selectList(MaintanencePlanOperateExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MaintanencePlanOperateDO>()
                .eqIfPresent(MaintanencePlanOperateDO::getBpmMaintanencePlanId, reqVO.getBpmMaintanencePlanId())
                .eqIfPresent(MaintanencePlanOperateDO::getType, reqVO.getType())
                .eqIfPresent(MaintanencePlanOperateDO::getBelong, reqVO.getBelong())
                .betweenIfPresent(MaintanencePlanOperateDO::getPlanTime, reqVO.getPlanTime())
                .betweenIfPresent(MaintanencePlanOperateDO::getScheduleTime, reqVO.getScheduleTime())
                .eqIfPresent(MaintanencePlanOperateDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(MaintanencePlanOperateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MaintanencePlanOperateDO::getId));
    }

    /**
     * 返回暂存保养计划中符合时间查询范围的暂存数据
     * @param reqVO
     * @return
     */
    default List<MaintanencePlanOperateDO> selectByScheduleTime(MaintanencePlanPageReqVO reqVO) {
        LambdaQueryWrapperX<MaintanencePlanOperateDO> wrapperX = new LambdaQueryWrapperX<>();
        // 有这两个值是web端 否则是pad端
        if (reqVO.getScheduleTime() != null && reqVO.getScheduleTime().length == 2) {
            wrapperX.between(MaintanencePlanOperateDO::getScheduleTime,
                    reqVO.getScheduleTime()[0], reqVO.getScheduleTime()[1]);
            wrapperX.isNull(MaintanencePlanOperateDO::getProcessInstanceId);
            return selectList(wrapperX);
        }else {
            if (Objects.nonNull(reqVO.getPlanTimeQueryStart())){
                wrapperX.ge(MaintanencePlanOperateDO::getScheduleTime,reqVO.getPlanTimeQueryStart());
            }
            if (Objects.nonNull(reqVO.getPlanTimeQueryEnd())){
                wrapperX.le(MaintanencePlanOperateDO::getScheduleTime,reqVO.getPlanTimeQueryEnd());
            }
            // 有任一传值  就查询符合时间的暂存数据
            if (Objects.nonNull(reqVO.getPlanTimeQueryStart()) || Objects.nonNull(reqVO.getPlanTimeQueryEnd())){
                wrapperX.isNull(MaintanencePlanOperateDO::getProcessInstanceId);
                return selectList(wrapperX);
            }
        }
        return Collections.emptyList();
    }

    /**
     * 为空 代表是审批前的镜像表数据 不为空 代表已经被审批完的历史修改数据
     * @param maintanencePlanId
     * @return
     */
    default MaintanencePlanOperateDO selectByPlanIdAndNullProcessInstanceId(Long maintanencePlanId){
        return selectOne(new LambdaQueryWrapperX<MaintanencePlanOperateDO>()
                .eq(MaintanencePlanOperateDO::getBpmMaintanencePlanId,maintanencePlanId)
                .isNull(MaintanencePlanOperateDO::getProcessInstanceId));
    }

    @Delete("delete from bpm_maintanence_plan_operate where bpm_maintanence_plan_id = #{planId} and process_instance_id is null")
    void deleteByPlanIdAndInstanceIdIsNull(@Param("planId") Long planId);


    default List<MaintanencePlanOperateDO> selectByProcessInstanceId(String processInstanceId){
        return selectList(new LambdaQueryWrapperX<MaintanencePlanOperateDO>()
                .eq(MaintanencePlanOperateDO::getProcessInstanceId,processInstanceId));
    }

    default List<MaintanencePlanOperateDO> selectByPlanIdsAndNullInstance(List<Long> planIds){
        return selectList(new LambdaQueryWrapperX<MaintanencePlanOperateDO>()
                .in(MaintanencePlanOperateDO::getBpmMaintanencePlanId,planIds)
                .isNull(MaintanencePlanOperateDO::getProcessInstanceId));
    }
}
