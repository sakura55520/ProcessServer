package com.cczn.pms.module.bpm.dal.mysql.maintanenceplan;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanApprovalEnum;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanApprovalEnum.生效中;
import static com.cczn.pms.module.bpm.enums.definition.BpmMaintanencePlanWrapperEnum.未开始;

/**
 * 保养计划 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface MaintanencePlanMapper extends BaseMapperX<MaintanencePlanDO> {

    default PageResult<MaintanencePlanDO> selectPage(MaintanencePlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eqIfPresent(MaintanencePlanDO::getUserId, reqVO.getUserId())
                .eqIfPresent(MaintanencePlanDO::getType, reqVO.getType())
                .eqIfPresent(MaintanencePlanDO::getBelong, reqVO.getBelong())
                .betweenIfPresent(MaintanencePlanDO::getActualCompleteTime, reqVO.getActualCompleteTime())
                .eqIfPresent(MaintanencePlanDO::getComment, reqVO.getComment())
                .betweenIfPresent(MaintanencePlanDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(MaintanencePlanDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(MaintanencePlanDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(MaintanencePlanDO::getPlanTime, reqVO.getPlanTime())
                .betweenIfPresent(MaintanencePlanDO::getScheduleTime, reqVO.getScheduleTime())
                .eqIfPresent(MaintanencePlanDO::getStatus, reqVO.getStatus())
                .orderByDesc(MaintanencePlanDO::getId));
    }

    default Long selectCount(MaintanencePlanDO reqVO) {
        return selectCount(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eqIfPresent(MaintanencePlanDO::getUserId, reqVO.getUserId())
                .eqIfPresent(MaintanencePlanDO::getType, reqVO.getType())
                .eqIfPresent(MaintanencePlanDO::getBelong, reqVO.getBelong())
                .eqIfPresent(MaintanencePlanDO::getComment, reqVO.getComment())
                .eqIfPresent(MaintanencePlanDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(MaintanencePlanDO::getEqpName, reqVO.getEqpName())
                .eqIfPresent(MaintanencePlanDO::getStatus, reqVO.getStatus())
                .orderByDesc(MaintanencePlanDO::getId));
    }

    /**
     * 获取生效中的保养计划
     * @param time
     * @return
     */
    default List<MaintanencePlanDO> selectToStart(LocalDateTime time) {
        return selectList(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .leIfPresent(MaintanencePlanDO::getScheduleTime, time)
                .eqIfPresent(MaintanencePlanDO::getStatus, 未开始.getId())
                .eqIfPresent(MaintanencePlanDO::getApprovalStatus,生效中.getId())
                .isNotNull(MaintanencePlanDO::getScheduleTime));
    }


    default List<MaintanencePlanDO> selectList(MaintanencePlanExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eqIfPresent(MaintanencePlanDO::getUserId, reqVO.getUserId())
                .eqIfPresent(MaintanencePlanDO::getType, reqVO.getType())
                .eqIfPresent(MaintanencePlanDO::getBelong, reqVO.getBelong())
                .betweenIfPresent(MaintanencePlanDO::getActualCompleteTime, reqVO.getActualCompleteTime())
                .eqIfPresent(MaintanencePlanDO::getComment, reqVO.getComment())
                .betweenIfPresent(MaintanencePlanDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(MaintanencePlanDO::getEqpId, reqVO.getEqpId())
                .likeIfPresent(MaintanencePlanDO::getEqpName, reqVO.getEqpName())
                .betweenIfPresent(MaintanencePlanDO::getPlanTime, reqVO.getPlanTime())
                .betweenIfPresent(MaintanencePlanDO::getScheduleTime, reqVO.getScheduleTime())
                .eqIfPresent(MaintanencePlanDO::getStatus, reqVO.getStatus())
                .orderByDesc(MaintanencePlanDO::getId));
    }

    default Long selectIdBelong(MaintanencePlanExcelVO row) {
        return selectCount(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eq(MaintanencePlanDO::getBelong, row.getBelong())
                .eq(MaintanencePlanDO::getPlanTime, row.getPlanTime())
                .eq(MaintanencePlanDO::getEqpId, row.getEqpId())
                .ne(MaintanencePlanDO::getId, row.getId())
        );
    }

    default Long selectBelong(MaintanencePlanExcelVO row) {
        return selectCount(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eq(MaintanencePlanDO::getPlanTime, row.getPlanTime())
                .eq(MaintanencePlanDO::getBelong, row.getBelong())
                .eq(MaintanencePlanDO::getEqpId, row.getEqpId())
        );
    }

    default Long selectBelongTypeCreate(MaintanencePlanCreateReqVO row) {
        return selectCount(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eq(MaintanencePlanDO::getBelong, row.getBelong())
                .eq(MaintanencePlanDO::getPlanTime, row.getPlanTime())
                .eq(MaintanencePlanDO::getEqpId, row.getEqpId())
        );
    }

    default Long selectBelongTypeUpdate(MaintanencePlanUpdateReqVO row) {
        return selectCount(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eq(MaintanencePlanDO::getBelong, row.getBelong())
                .eq(MaintanencePlanDO::getPlanTime, row.getPlanTime())
                .eq(MaintanencePlanDO::getEqpId, row.getEqpId())
                .ne(MaintanencePlanDO::getId, row.getId())
        );
    }


    /**
     * 根据保养工单id查排期时间
     * @param id
     * @return
     */
    default MaintanencePlanDO selectByMaintanenceId(Long id){
        MPJLambdaWrapper<MaintanencePlanDO> wrapper = JoinWrappers.lambda(MaintanencePlanDO.class)
                .select(MaintanencePlanDO::getScheduleTime)
                .innerJoin(MaintanencePlanBpmInstanceDO.class,
                        MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId,
                        MaintanencePlanDO::getId)
                .eqIfAbsent(MaintanencePlanBpmInstanceDO::getBpmMaintanenceId, id);
        return selectOne(wrapper);
    }

    @Select({
            "<script>",
            "SELECT count(*) FROM bpm_maintanence_plan WHERE  eqp_id = #{eqpId} AND belong = #{belong} " +
                    "AND MONTH(schedule_time) = #{scheduleMonth} and deleted = 0",
            "<if test= \"id != null\">",
            "and id != #{id}",
            "</if>",
            "</script>"
    })
    Long selectScheduleCreate(@Param("belong") String belong,@Param("scheduleMonth") Integer scheduleMonth,@Param("eqpId") Long eqpId,@Param("id") Long id);


    @Select({
            "<script>",
            "SELECT count(*) FROM bpm_maintanence_plan WHERE  eqp_id = #{eqpId} AND belong = #{belong} " +
                    "AND MONTH(plan_time) = #{planMonth} and deleted = 0" +
            "</script>"
    })
    Long selectPlanCreate(@Param("belong") String belong,@Param("planMonth") Integer planMonth,@Param("eqpId") Long eqpId);


    default List<MaintanencePlanDO> selectByProcessInstanceId(String processInstanceId){
        MPJLambdaWrapper<MaintanencePlanDO> wrapper = JoinWrappers.lambda(MaintanencePlanDO.class);
        wrapper.innerJoin(MaintanencePlanBpmInstanceDO.class,
                MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId,
                MaintanencePlanDO::getId)
                .eq(MaintanencePlanBpmInstanceDO::getProcessInstanceId,processInstanceId);
        return selectList(wrapper);
    }

    default List<MaintanencePlanDO> selectByPlanAndBelongList(MaintanencePlanUpdateReqVO updateReqVO) {
        return selectList(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .eq(MaintanencePlanDO::getPlanTime, updateReqVO.getPlanTime())
                .eq(MaintanencePlanDO::getBelong, updateReqVO.getBelong())
                .eq(MaintanencePlanDO::getEqpId, updateReqVO.getEqpId())
        );
    }

    default List<MaintanencePlanDO> selectApprovalList(){
        return selectList(new LambdaQueryWrapperX<MaintanencePlanDO>()
                .select(MaintanencePlanDO::getId,MaintanencePlanDO::getEqpName,MaintanencePlanDO::getEqpId,MaintanencePlanDO::getType,
                        MaintanencePlanDO::getBelong, MaintanencePlanDO::getScheduleTime,MaintanencePlanDO::getOperateFlag,BaseDO::getUpdateTime)
                .eq(MaintanencePlanDO::getApprovalStatus, BpmMaintanencePlanApprovalEnum.草稿.getId())
                .orderByDesc(BaseDO::getUpdateTime)
        );
    }
}
