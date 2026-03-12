package com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.BpmDeviceMaintanenceExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.BpmDeviceMaintanencePageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.cczn.pms.module.bpm.enums.task.BpmProcessInstanceResultEnum;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * BPM 机器维修工作流 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceMaintanenceMapper extends BaseMapperX<BpmDeviceMaintanenceDO> {

    default List<BpmDeviceMaintanenceDO> selectByInstance(String instanceId) {
        LambdaQueryWrapperX<BpmDeviceMaintanenceDO> wrapper = new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                .eqIfPresent(BpmDeviceMaintanenceDO::getProcessInstanceId, instanceId);
        return selectList(wrapper);
    }


    default PageResult<BpmDeviceMaintanenceDO> selectEqpPage(BpmDeviceMaintanencePageReqVO reqVO) {
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .selectAll(BpmDeviceMaintanenceDO.class)
                .distinct()
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceMaintanenceDO::getProcessInstanceId)
                .eq(BpmDeviceMaintanenceModuleRelationDO::getEqpId, reqVO.getEqpId())
                .eqIfAbsent(BpmDeviceMaintanenceDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime);
        Page<BpmDeviceMaintanenceDO> recordPage = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), BpmDeviceMaintanenceDO.class, wrapper);
        PageResult<BpmDeviceMaintanenceDO> result = new PageResult<>();
        result.setList(recordPage.getRecords());
        result.setTotal(recordPage.getTotal());
        return result;
    }

    default PageResult<BpmDeviceMaintanenceDO> selectPage(BpmDeviceMaintanencePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                .eqIfPresent(BpmDeviceMaintanenceDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(BpmDeviceMaintanenceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmDeviceMaintanenceDO::getUserId, reqVO.getUserId())
                .eqIfPresent(BpmDeviceMaintanenceDO::getType, reqVO.getType())
                .eqIfPresent(BpmDeviceMaintanenceDO::getReason, reqVO.getReason())
                .eqIfPresent(BpmDeviceMaintanenceDO::getResult, reqVO.getResult())
                .eqIfPresent(BpmDeviceMaintanenceDO::getWrapResult, reqVO.getWrapResult())
                .orderByDesc(BpmDeviceMaintanenceDO::getId));
    }

    default IPage<BpmDeviceMaintanenceDO> selectAppPage(BpmDeviceMaintanencePageReqVO reqVO, Integer wrapResult,
                                                        boolean completeFlag,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = getAppFilterMapper(reqVO.getEqpId(), wrapResult,
                completeFlag, factoryEqpIds,reqVO.getStartTime(),reqVO.getEndTime(),reqVO.getProcessInstanceId());
        // 先查出所有id再去查对应记录数据
        Page<BpmDeviceMaintanenceDO> result = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()),BpmDeviceMaintanenceDO.class, wrapper);
        List<Long> ids = result.getRecords().stream().map(BpmDeviceMaintanenceDO::getId).collect(Collectors.toList());
        // 反查记录
        if (CollUtil.isNotEmpty(ids)){
            List<BpmDeviceMaintanenceDO> records = selectList(new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                    .in(BpmDeviceMaintanenceDO::getId,ids).orderByDesc(BaseDO::getCreateTime));
            result.setRecords(records);
        }
        return result;
    }

    default MPJLambdaWrapper<BpmDeviceMaintanenceDO> getAppFilterMapper(Long eqpId, Integer wrapResult,
                                                                        boolean completeFlag,List<Long> factoryEqpIds,
                                                                        LocalDateTime startTime,LocalDateTime endTime,
                                                                        String processInstanceId){
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .select(BpmDeviceMaintanenceDO::getId)
                .distinct()
                .eq(BpmDeviceMaintanenceDO::getWrapResult, wrapResult)
                .eqIfAbsent(BpmDeviceMaintanenceDO::getProcessInstanceId, processInstanceId)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceMaintanenceDO::getProcessInstanceId)
                .eqIfAbsent(BpmDeviceMaintanenceModuleRelationDO::getEqpId, eqpId)
                .geIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,startTime)
                .leIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,endTime)
                .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceMaintanenceModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (completeFlag){
            wrapper.ge(BpmDeviceMaintanenceDO::getEndTime, LocalDateTimeUtil.beginOfDay(LocalDateTime.now()))
                    .le(BpmDeviceMaintanenceDO::getEndTime, LocalDateTimeUtil.endOfDay(LocalDateTime.now()));
        }
        return wrapper;
    }

    default IPage<BpmDeviceMaintanenceDO> selectWebPage(BpmDeviceMaintanencePageReqVO reqVO, Integer wrapResult, Set<Long> treeIds,List<Long> factoryEqpIds,Long userId) {
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .select(BpmDeviceMaintanenceDO::getId)
                .distinct()
                .eq(BpmDeviceMaintanenceDO::getWrapResult, wrapResult)
                .like(BpmDeviceMaintanenceDO::getReason, reqVO.getReason())
                .in(BpmDeviceMaintanenceDO::getBpmProcessTreeId, treeIds)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceMaintanenceDO::getProcessInstanceId)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .geIfAbsent(BpmDeviceMaintanenceDO::getCreateTime, CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[0] : null)
                .leIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[1] : null)
                .eqIfAbsent(BpmDeviceMaintanenceDO::getProcessInstanceId,reqVO.getProcessInstanceId())
                .eqIfAbsent(BpmDeviceMaintanenceDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceMaintanenceModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (reqVO.getOnlySelfFlag()){
            wrapper.eq(ProcessInstanceUserRelationDO::getUserId,userId);
        }
        if (StrUtil.isNotBlank(reqVO.getDirector())){
            wrapper.like(BpmDeviceMaintanenceDO::getDirector, reqVO.getDirector());
        }
        // 先查出所有id再去查对应记录数据
        Page<BpmDeviceMaintanenceDO> result = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()),BpmDeviceMaintanenceDO.class, wrapper);
        List<Long> ids = result.getRecords().stream().map(BpmDeviceMaintanenceDO::getId).collect(Collectors.toList());
        // 反查记录
        if (CollUtil.isNotEmpty(ids)){
            List<BpmDeviceMaintanenceDO> records =  selectList(new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                    .in(BpmDeviceMaintanenceDO::getId,ids).orderByDesc(BaseDO::getCreateTime));
            result.setRecords(records);
        }
        return result;
    }


    default IPage<BpmDeviceMaintanenceDO> selectAdminWebPage(BpmDeviceMaintanencePageReqVO reqVO, Integer wrapResult, Set<Long> treeIds,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .selectAll(BpmDeviceMaintanenceDO.class)
                .distinct()
                .eq(BpmDeviceMaintanenceDO::getWrapResult, wrapResult)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .eqIfAbsent(BpmDeviceMaintanenceModuleRelationDO::getEqpId,
                        reqVO.getEqpId())
                .like(BpmDeviceMaintanenceDO::getReason, reqVO.getReason())
                .in(BpmDeviceMaintanenceDO::getBpmProcessTreeId, treeIds)
                .geIfAbsent(BpmDeviceMaintanenceDO::getCreateTime, CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[0] : null)
                .leIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[1] : null)
                .eqIfAbsent(BpmDeviceMaintanenceDO::getProcessInstanceId,reqVO.getProcessInstanceId())
                .eqIfAbsent(BpmDeviceMaintanenceDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceMaintanenceModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (StrUtil.isNotBlank(reqVO.getDirector())){
            wrapper.like(BpmDeviceMaintanenceDO::getDirector, reqVO.getDirector());
        }
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }

    default IPage<BpmDeviceMaintanenceDO> selectAdminAppPage(BpmDeviceMaintanencePageReqVO reqVO, Integer wrapResult,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = getAdminAppMapper(reqVO.getEqpId(), wrapResult, factoryEqpIds,
                reqVO.getStartTime(),reqVO.getEndTime(),reqVO.getProcessInstanceId());
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }

    default MPJLambdaWrapper<BpmDeviceMaintanenceDO> getAdminAppMapper(Long eqpId, Integer wrapResult,List<Long> factoryEqpIds,
                                                                       LocalDateTime startTime,LocalDateTime endTime,String processInstanceId){
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .selectAll(BpmDeviceMaintanenceDO.class)
                .distinct()
                .eq(BpmDeviceMaintanenceDO::getWrapResult, wrapResult)
                .eqIfAbsent(BpmDeviceMaintanenceDO::getProcessInstanceId, processInstanceId)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .eqIfAbsent(BpmDeviceMaintanenceModuleRelationDO::getEqpId, eqpId)
                .geIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,startTime)
                .leIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,endTime)
                .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceMaintanenceModuleRelationDO::getEqpId,factoryEqpIds);
        }
        return wrapper;
    }


    default List<BpmDeviceMaintanenceDO> selectWebMyAll(Integer wrapResult,
                                                        Set<Long> processTreeIds,Boolean displayFlag) {

        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .select(BpmDeviceMaintanenceDO::getId)
                .distinct()
                .eq(BpmDeviceMaintanenceDO::getWrapResult, wrapResult)
                .eqIfAbsent(BpmDeviceMaintanenceDO::getDisplayFlag,displayFlag)
                .in(BpmDeviceMaintanenceDO::getBpmProcessTreeId, processTreeIds)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceMaintanenceDO::getProcessInstanceId)
                .orderByDesc(BpmDeviceMaintanenceDO::getId);
        return selectJoinList(BpmDeviceMaintanenceDO.class, wrapper);
    }


    default Long selectAppMyAllNew(Long eqpId, Integer wrapResult,
                                   boolean completeFlag,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = getAppFilterMapper(eqpId, wrapResult, completeFlag,
                factoryEqpIds,null,null,null);
        return (long)selectJoinList(BpmDeviceMaintanenceDO.class,wrapper).size();
    }


    default List<BpmDeviceMaintanenceDO> selectAdminWebMyAll(Integer wrapResult, Set<Long> processTreeIds,Boolean displayFlag) {
        LambdaQueryWrapperX<BpmDeviceMaintanenceDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eqIfPresent(BpmDeviceMaintanenceDO::getDisplayFlag,displayFlag)
                .eq(BpmDeviceMaintanenceDO::getWrapResult, wrapResult)
                .in(BpmDeviceMaintanenceDO::getBpmProcessTreeId, processTreeIds)
                .orderByDesc(BpmDeviceMaintanenceDO::getId)
                .select(BpmDeviceMaintanenceDO::getId);
        return selectList(wrapper);
    }


    default Long selectAdminAppMyAllNew(Long eqpId, Integer wrapResult,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = getAdminAppMapper(eqpId, wrapResult, factoryEqpIds,null,null,null);
        return (long)selectList(wrapper).size();
    }

    default List<BpmDeviceMaintanenceDO> selectList(BpmDeviceMaintanenceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmDeviceMaintanenceDO>()
                .eqIfPresent(BpmDeviceMaintanenceDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(BpmDeviceMaintanenceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmDeviceMaintanenceDO::getUserId, reqVO.getUserId())
                .eqIfPresent(BpmDeviceMaintanenceDO::getType, reqVO.getType())
                .eqIfPresent(BpmDeviceMaintanenceDO::getReason, reqVO.getReason())
                .eqIfPresent(BpmDeviceMaintanenceDO::getResult, reqVO.getResult())
                .eqIfPresent(BpmDeviceMaintanenceDO::getWrapResult, reqVO.getWrapResult())
                .orderByDesc(BpmDeviceMaintanenceDO::getId));
    }

    default List<BpmDeviceMaintanenceDO> getByEqpId(Long eqpId){
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .eq( BpmDeviceMaintanenceModuleRelationDO::getEqpId,eqpId)
                .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime);
        return selectList(wrapper);
    }

    /**
     * 查找最近一条设备保养单
     * @param eqpId
     * @return
     */
    default BpmDeviceMaintanenceDO selectLastLimitOne(Long eqpId){
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .select(BpmDeviceMaintanenceDO::getId)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .eqIfAbsent(BpmDeviceMaintanenceModuleRelationDO::getEqpId, eqpId)
                .eq(BpmDeviceMaintanenceDO::getWrapResult, BpmPmsWrapperEnum.已接单.getId())
                .orderByDesc(BpmDeviceMaintanenceDO::getId)
                .last("limit 1");
        return selectOne(wrapper);
    }

    /**
     * 查找最近一条完成的保养单
     * @param eqpId
     * @return
     */
    default BpmDeviceMaintanenceDO selectLastCompletedLimitOne(Long eqpId){
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .selectAll(BpmDeviceMaintanenceDO.class)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceMaintanenceDO::getId)
                .eqIfAbsent(BpmDeviceMaintanenceModuleRelationDO::getEqpId, eqpId)
                .eq(BpmDeviceMaintanenceDO::getWrapResult, BpmPmsWrapperEnum.已完成.getId())
                .eq(BpmDeviceMaintanenceDO::getResult, BpmProcessInstanceResultEnum.APPROVE.getResult())
                .orderByDesc(BpmDeviceMaintanenceDO::getId)
                .last("limit 1");
        return selectOne(wrapper);
    }

    @Update("update ACT_HI_TASKINST set START_TIME_ = #{createTime} , END_TIME_= #{endTime} ,DURATION_ = #{duration} where PROC_INST_ID_ = #{processInstanceId}  and NAME_ = #{taskName}")
    void updateActHiTaskInst(@Param("processInstanceId") String processInstanceId, @Param("taskName") String taskName,
                             @Param("createTime") LocalDateTime createTime, @Param("endTime") LocalDateTime endTime,
                             @Param("duration") long duration);

    default Page<BpmDeviceMaintanenceDO> getPageByEqpId(BpmDeviceMaintanencePageReqVO vo){
        MPJLambdaWrapper<BpmDeviceMaintanenceDO> wrapper = JoinWrappers.lambda(BpmDeviceMaintanenceDO.class)
                .innerJoin(BpmDeviceMaintanenceModuleRelationDO.class,
                        BpmDeviceMaintanenceModuleRelationDO::getDeviceMaintanenceId,
                        BpmDeviceCheckDO::getId)
                .orderByDesc(BpmDeviceMaintanenceDO::getCreateTime)
                .eq(BpmDeviceMaintanenceModuleRelationDO::getEqpId,vo.getEqpId())
                .geIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,vo.getStartTime())
                .leIfAbsent(BpmDeviceMaintanenceDO::getCreateTime,vo.getEndTime());
        return selectJoinPage(new Page<>(vo.getPageNo(), vo.getPageSize()), BpmDeviceMaintanenceDO.class, wrapper);
    }
}
