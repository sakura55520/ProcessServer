package com.cczn.pms.module.bpm.dal.mysql.maintanenceplanbpminstance;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.MaintanencePlanBpmInstanceExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.MaintanencePlanBpmInstancePageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 保养计划-流程实例关联 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface MaintanencePlanBpmInstanceMapper extends BaseMapperX<MaintanencePlanBpmInstanceDO> {

    default PageResult<MaintanencePlanBpmInstanceDO> selectPage(MaintanencePlanBpmInstancePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaintanencePlanBpmInstanceDO>()
                .eqIfPresent(MaintanencePlanBpmInstanceDO::getBpmMaintanenceId, reqVO.getBpmMaintanenceId())
                .eqIfPresent(MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId, reqVO.getBpmMaintanencePlanId())
                .eqIfPresent(MaintanencePlanBpmInstanceDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(MaintanencePlanBpmInstanceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MaintanencePlanBpmInstanceDO::getId));
    }

    default List<MaintanencePlanBpmInstanceDO> selectByInstance(String instanceId) {
        LambdaQueryWrapperX<MaintanencePlanBpmInstanceDO> wrapper = new LambdaQueryWrapperX<MaintanencePlanBpmInstanceDO>()
                .eqIfPresent(MaintanencePlanBpmInstanceDO::getProcessInstanceId, instanceId);
        return selectList(wrapper);
    }


    default List<MaintanencePlanBpmInstanceDO> selectList(MaintanencePlanBpmInstanceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MaintanencePlanBpmInstanceDO>()
                .eqIfPresent(MaintanencePlanBpmInstanceDO::getBpmMaintanenceId, reqVO.getBpmMaintanenceId())
                .eqIfPresent(MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId, reqVO.getBpmMaintanencePlanId())
                .eqIfPresent(MaintanencePlanBpmInstanceDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(MaintanencePlanBpmInstanceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MaintanencePlanBpmInstanceDO::getId));
    }

    default int deleteByMaintanencePlanId(Long bpmMaintanencePlanId) {
        return delete(new LambdaQueryWrapperX<MaintanencePlanBpmInstanceDO>()
                .eq(MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId, bpmMaintanencePlanId)
        );
    }

    default List<MaintanencePlanBpmInstanceDO> selectByPlanIds(List<Long> planIds){
        return selectList(new LambdaQueryWrapperX<MaintanencePlanBpmInstanceDO>()
                .inIfPresent(MaintanencePlanBpmInstanceDO::getBpmMaintanencePlanId,planIds)
                .orderByDesc(MaintanencePlanBpmInstanceDO::getId));
    }

}
