package com.cczn.pms.module.bpm.dal.mysql.maintanenceplan;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.MaintanencePlanPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanEqpDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 保养计划 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface MaintanencePlanRelationMapper extends BaseMapperX<MaintanencePlanEqpDO> {

    default MaintanencePlanEqpDO selectById(Long id) {
        MPJLambdaWrapper<MaintanencePlanEqpDO> wrapper =
                JoinWrappers.lambda(MaintanencePlanEqpDO.class)
                        .selectAll(MaintanencePlanDO.class)//查询user表全部字段
                        .innerJoin(EqpDO.class, EqpDO::getId, MaintanencePlanDO::getEqpId)
                        .selectAs(EqpDO::getCategory, MaintanencePlanEqpDO::getCategory)
                        .eq(MaintanencePlanEqpDO::getId,
                                id);

        return selectOne(wrapper);
    }

    default IPage<MaintanencePlanEqpDO> selectPageWithEqp(MaintanencePlanPageReqVO reqVO, List<Long> maintanencePlanIds) {
        MPJLambdaWrapper<MaintanencePlanEqpDO> wrapper =
                JoinWrappers.lambda(MaintanencePlanEqpDO.class)
                        .selectAll(MaintanencePlanDO.class)//查询user表全部字段
                        .innerJoin(EqpDO.class, EqpDO::getId, MaintanencePlanDO::getEqpId)
                        .selectAs(EqpDO::getCategory, MaintanencePlanEqpDO::getCategory)
                        .selectAs(EqpDO::getDepartment,
                                MaintanencePlanEqpDO::getDepartment)
                        .eqIfAbsent(MaintanencePlanEqpDO::getUserId,
                                reqVO.getUserId())
                        .eqIfAbsent(MaintanencePlanEqpDO::getType, reqVO.getType())
                        .eqIfAbsent(MaintanencePlanEqpDO::getBelong, reqVO.getBelong())
//                        .betweenIfPresent(MaintanencePlanEqpDO::getPlanCompleteTime, reqVO.getPlanCompleteTime())
//                        .betweenIfPresent(MaintanencePlanEqpDO::getActualCompleteTime, reqVO.getActualCompleteTime())
                        .eqIfAbsent(MaintanencePlanEqpDO::getComment, reqVO.getComment())
//                        .betweenIfPresent(MaintanencePlanEqpDO::getCreateTime, reqVO.getCreateTime())
                        .eqIfAbsent(MaintanencePlanEqpDO::getEqpId, reqVO.getEqpId())
                        .eqIfAbsent(MaintanencePlanEqpDO::getStatus, reqVO.getStatus())
                        .likeIfAbsent(MaintanencePlanEqpDO::getEqpName,
                                reqVO.getEqpName())
                        .orderByDesc(MaintanencePlanEqpDO::getScheduleTime)
                        .orderByDesc(MaintanencePlanEqpDO::getUpdateTime);

        if (reqVO.getPlanTimeQueryStart() != null) {
            if (CollUtil.isEmpty(maintanencePlanIds)){
                wrapper.ge(MaintanencePlanEqpDO::getScheduleTime, reqVO.getPlanTimeQueryStart());
            }else {
                wrapper.and(o->o.ge(MaintanencePlanEqpDO::getScheduleTime, reqVO.getPlanTimeQueryStart())
                                .or()
                                .in(MaintanencePlanEqpDO::getId,maintanencePlanIds));
            }

        }

        if (reqVO.getPlanTimeQueryEnd() != null) {
            if (CollUtil.isEmpty(maintanencePlanIds)){
                wrapper.le(MaintanencePlanEqpDO::getScheduleTime, reqVO.getPlanTimeQueryEnd());
            }else {
                wrapper.and(o->o.le(MaintanencePlanEqpDO::getScheduleTime, reqVO.getPlanTimeQueryEnd())
                        .or()
                        .in(MaintanencePlanEqpDO::getId,maintanencePlanIds));
            }
        }

        if (reqVO.getPlanTime() != null && reqVO.getPlanTime().length == 2) {
            wrapper =
                    wrapper.between(MaintanencePlanEqpDO::getScheduleTime,
                            reqVO.getPlanTime()[0], reqVO.getPlanTime()[1]);
        }

        if (reqVO.getScheduleTime() != null && reqVO.getScheduleTime().length == 2) {
            if (CollUtil.isEmpty(maintanencePlanIds)){
                wrapper =
                        wrapper.between(MaintanencePlanEqpDO::getScheduleTime,
                                reqVO.getScheduleTime()[0], reqVO.getScheduleTime()[1]);
            }else {
                wrapper.and(o->o.between(MaintanencePlanEqpDO::getScheduleTime, reqVO.getScheduleTime()[0], reqVO.getScheduleTime()[1])
                        .or()
                        .in(MaintanencePlanEqpDO::getId,maintanencePlanIds));
            }
        }

        if (reqVO.getActualCompleteTime() != null && reqVO.getActualCompleteTime().length == 2) {
            wrapper =
                    wrapper.between(MaintanencePlanEqpDO::getActualCompleteTime,
                            reqVO.getActualCompleteTime()[0], reqVO.getActualCompleteTime()[1]);
        }

        if (reqVO.getCreateTime() != null && reqVO.getCreateTime().length == 2) {
            wrapper =
                    wrapper.between(MaintanencePlanEqpDO::getCreateTime,
                            reqVO.getCreateTime()[0], reqVO.getCreateTime()[1]);
        }
        if (CollUtil.isNotEmpty(reqVO.getTreeIds())){
            wrapper.in(EqpDO::getTreeId, reqVO.getTreeIds());
        }
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }


    default List<MaintanencePlanEqpDO> selectListWithEqp(MaintanencePlanPageReqVO reqVO, List<Long> maintanencePlanIds){
        MPJLambdaWrapper<MaintanencePlanEqpDO> wrapper =
                JoinWrappers.lambda(MaintanencePlanEqpDO.class)
                        .selectAll(MaintanencePlanDO.class)//查询user表全部字段
                        .innerJoin(EqpDO.class, EqpDO::getId, MaintanencePlanDO::getEqpId)
                        .selectAs(EqpDO::getCategory, MaintanencePlanEqpDO::getCategory)
                        .selectAs(EqpDO::getDepartment,
                                MaintanencePlanEqpDO::getDepartment)
                        .eqIfAbsent(MaintanencePlanEqpDO::getUserId,
                                reqVO.getUserId())
                        .eqIfAbsent(MaintanencePlanEqpDO::getType, reqVO.getType())
                        .eqIfAbsent(MaintanencePlanEqpDO::getBelong, reqVO.getBelong())
                        .eqIfAbsent(MaintanencePlanEqpDO::getComment, reqVO.getComment())
                        .eqIfAbsent(MaintanencePlanEqpDO::getEqpId, reqVO.getEqpId())
                        .eqIfAbsent(MaintanencePlanEqpDO::getStatus, reqVO.getStatus())
                        .likeIfAbsent(MaintanencePlanEqpDO::getEqpName,
                                reqVO.getEqpName())
                        .eqIfAbsent(MaintanencePlanEqpDO::getApprovalStatus,reqVO.getApprovalStatus())
                        .orderByDesc(MaintanencePlanEqpDO::getId);

        if (reqVO.getScheduleTime() != null && reqVO.getScheduleTime().length == 2) {
            if (CollUtil.isEmpty(maintanencePlanIds)){
                wrapper =
                        wrapper.between(MaintanencePlanEqpDO::getScheduleTime,
                                reqVO.getScheduleTime()[0], reqVO.getScheduleTime()[1]);
            }else {
                wrapper.and(o->o.between(MaintanencePlanEqpDO::getScheduleTime, reqVO.getScheduleTime()[0], reqVO.getScheduleTime()[1])
                        .or()
                        .in(MaintanencePlanEqpDO::getId,maintanencePlanIds));
            }
        }

        if (reqVO.getActualCompleteTime() != null && reqVO.getActualCompleteTime().length == 2) {
            wrapper =
                    wrapper.between(MaintanencePlanEqpDO::getActualCompleteTime,
                            reqVO.getActualCompleteTime()[0], reqVO.getActualCompleteTime()[1]);
        }

        if (reqVO.getCreateTime() != null && reqVO.getCreateTime().length == 2) {
            wrapper =
                    wrapper.between(MaintanencePlanEqpDO::getCreateTime,
                            reqVO.getCreateTime()[0], reqVO.getCreateTime()[1]);
        }
        if (CollUtil.isNotEmpty(reqVO.getTreeIds())){
            wrapper.in(EqpDO::getTreeId, reqVO.getTreeIds());
        }
        return selectList(wrapper);
    }

    @Override
    default List<MaintanencePlanEqpDO> selectList() {
        return BaseMapperX.super.selectList();
    }
}
