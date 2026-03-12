package com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.BpmDeviceRepairEqpIdVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.BpmDeviceRepairExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.BpmDeviceRepairPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * BPM 机器维修工作流 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface BpmDeviceRepairMapper extends BaseMapperX<BpmDeviceRepairDO> {

    default List<BpmDeviceRepairDO> selectByInstance(String instanceId) {
        LambdaQueryWrapperX<BpmDeviceRepairDO> wrapper = new LambdaQueryWrapperX<BpmDeviceRepairDO>()
                .eqIfPresent(BpmDeviceRepairDO::getProcessInstanceId, instanceId);
        return selectList(wrapper);
    }


    default PageResult<BpmDeviceRepairDO> selectEqpPage(BpmDeviceRepairPageReqVO reqVO) {
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .selectAll(BpmDeviceRepairDO.class)
                .distinct()
                .innerJoin(BpmDeviceRepairModuleRelationDO.class,
                        BpmDeviceRepairModuleRelationDO::getDeviceRepairId,
                        BpmDeviceRepairDO::getId)
                .eq(BpmDeviceRepairModuleRelationDO::getEqpId, reqVO.getEqpId())
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceRepairDO::getProcessInstanceId)
                .eqIfAbsent(BpmDeviceRepairDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceRepairDO::getCreateTime);
        Page<BpmDeviceRepairDO> recordPage = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), BpmDeviceRepairDO.class, wrapper);
        PageResult<BpmDeviceRepairDO> result = new PageResult<>();
        result.setList(recordPage.getRecords());
        result.setTotal(recordPage.getTotal());
        return result;
    }

    default PageResult<BpmDeviceRepairDO> selectPage(BpmDeviceRepairPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmDeviceRepairDO>()
                .eqIfPresent(BpmDeviceRepairDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(BpmDeviceRepairDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmDeviceRepairDO::getUserId, reqVO.getUserId())
                .eqIfPresent(BpmDeviceRepairDO::getType, reqVO.getType())
                .eqIfPresent(BpmDeviceRepairDO::getReason, reqVO.getReason())
                .eqIfPresent(BpmDeviceRepairDO::getResult, reqVO.getResult())
                .eqIfPresent(BpmDeviceRepairDO::getWrapResult, reqVO.getWrapResult())
                .orderByDesc(BpmDeviceRepairDO::getId));
    }

    default IPage<BpmDeviceRepairDO> selectAppPage(BpmDeviceRepairPageReqVO reqVO, Integer wrapResult,
                                                   boolean completeFlag,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = getAppFilterMapper(wrapResult, reqVO.getEqpId(), completeFlag,
                factoryEqpIds,reqVO.getStartTime(),reqVO.getEndTime(),reqVO.getProcessInstanceId());
        // 先查出所有id再去查对应记录数据
        Page<BpmDeviceRepairDO> result = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()),BpmDeviceRepairDO.class, wrapper);
        List<Long> ids = result.getRecords().stream().map(BpmDeviceRepairDO::getId).collect(Collectors.toList());
        // 反查记录
        if (CollUtil.isNotEmpty(ids)){
            List<BpmDeviceRepairDO> records = selectList(new LambdaQueryWrapperX<BpmDeviceRepairDO>()
                    .in(BpmDeviceRepairDO::getId,ids).orderByDesc(BaseDO::getCreateTime));
            result.setRecords(records);
        }
        return result;
    }

    default  MPJLambdaWrapper<BpmDeviceRepairDO> getAppFilterMapper(Integer wrapResult,Long eqpId,boolean completeFlag,
                                                                    List<Long> factoryEqpIds,LocalDateTime startTime,
                                                                    LocalDateTime endTime,String processInstanceId){
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .select(BpmDeviceRepairDO::getId)
                .distinct()
                .eq(BpmDeviceRepairDO::getWrapResult, wrapResult)
                .eqIfAbsent(BpmDeviceRepairDO::getProcessInstanceId,processInstanceId)
                .innerJoin(BpmDeviceRepairModuleRelationDO.class,
                        BpmDeviceRepairModuleRelationDO::getDeviceRepairId,
                        BpmDeviceRepairDO::getId)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceRepairDO::getProcessInstanceId)
                .eqIfAbsent(BpmDeviceRepairModuleRelationDO::getEqpId, eqpId)
                .geIfAbsent(BpmDeviceRepairDO::getCreateTime,startTime)
                .leIfAbsent(BpmDeviceRepairDO::getCreateTime,endTime)
                .orderByDesc(BpmDeviceRepairDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceRepairModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (completeFlag){
            wrapper.ge(BpmDeviceRepairDO::getEndTime, LocalDateTimeUtil.beginOfDay(LocalDateTime.now()))
                    .le(BpmDeviceRepairDO::getEndTime, LocalDateTimeUtil.endOfDay(LocalDateTime.now()));
        }
        return wrapper;
    }

    default IPage<BpmDeviceRepairDO> selectWebPage(BpmDeviceRepairPageReqVO reqVO, Integer wrapResult,
                                                   Set<Long> treeIds, List<Long> factoryEqpIds,Long userId) {
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .select(BpmDeviceRepairDO::getId)
                .distinct()
                .eq(BpmDeviceRepairDO::getWrapResult, wrapResult)
                .like(BpmDeviceRepairDO::getReason, reqVO.getReason())
                .in(BpmDeviceRepairDO::getBpmProcessTreeId, treeIds)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceRepairDO::getProcessInstanceId)
                .innerJoin(BpmDeviceRepairModuleRelationDO.class,
                        BpmDeviceRepairModuleRelationDO::getDeviceRepairId,
                        BpmDeviceRepairDO::getId)
                .geIfAbsent(BpmDeviceRepairDO::getCreateTime, CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[0] : null)
                .leIfAbsent(BpmDeviceRepairDO::getCreateTime,CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[1] : null)
                .eqIfAbsent(BpmDeviceRepairDO::getProcessInstanceId,reqVO.getProcessInstanceId())
                .eqIfAbsent(BpmDeviceRepairDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceRepairDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceRepairModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (reqVO.getOnlySelfFlag()){
            wrapper.eq(ProcessInstanceUserRelationDO::getUserId,userId);
        }
        if (StrUtil.isNotBlank(reqVO.getDirector())){
            wrapper.like(BpmDeviceRepairDO::getDirector, reqVO.getDirector());
        }
        if (CollUtil.isNotEmpty(reqVO.getRepairIds())){
            wrapper.in(BpmDeviceRepairDO::getId,reqVO.getRepairIds());
        }
        // 先查出所有id再去查对应记录数据
        Page<BpmDeviceRepairDO> result = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()),BpmDeviceRepairDO.class, wrapper);
        List<Long> ids = result.getRecords().stream().map(BpmDeviceRepairDO::getId).collect(Collectors.toList());
        // 反查记录
        if (CollUtil.isNotEmpty(ids)){
            List<BpmDeviceRepairDO> records = selectList(new LambdaQueryWrapperX<BpmDeviceRepairDO>()
                    .in(BpmDeviceRepairDO::getId,ids).orderByDesc(BaseDO::getCreateTime));
            result.setRecords(records);
        }
        return result;
    }


    default IPage<BpmDeviceRepairDO> selectAdminWebPage(BpmDeviceRepairPageReqVO reqVO, Integer wrapResult, Set<Long> treeIds,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .selectAll(BpmDeviceRepairDO.class)
                .distinct()
                .eq(BpmDeviceRepairDO::getWrapResult, wrapResult)
                .innerJoin(BpmDeviceRepairModuleRelationDO.class,
                        BpmDeviceRepairModuleRelationDO::getDeviceRepairId,
                        BpmDeviceRepairDO::getId)
                .like(BpmDeviceRepairDO::getReason, reqVO.getReason())
                .in(BpmDeviceRepairDO::getBpmProcessTreeId, treeIds)
                .geIfAbsent(BpmDeviceRepairDO::getCreateTime, CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[0] : null)
                .leIfAbsent(BpmDeviceRepairDO::getCreateTime,CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[1] : null)
                .eqIfAbsent(BpmDeviceRepairDO::getProcessInstanceId,reqVO.getProcessInstanceId())
                .eqIfAbsent(BpmDeviceRepairDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceRepairDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceRepairModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (StrUtil.isNotBlank(reqVO.getDirector())){
            wrapper.like(BpmDeviceRepairDO::getDirector, reqVO.getDirector());
        }
        if (CollUtil.isNotEmpty(reqVO.getRepairIds())){
            wrapper.in(BpmDeviceRepairDO::getId,reqVO.getRepairIds());
        }
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }

    default IPage<BpmDeviceRepairDO> selectAdminAppPage(BpmDeviceRepairPageReqVO reqVO, Integer wrapResult,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = getAdminAppMapper(wrapResult, reqVO.getEqpId(), factoryEqpIds,
                reqVO.getStartTime(),reqVO.getEndTime(),reqVO.getProcessInstanceId());
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }

    default MPJLambdaWrapper<BpmDeviceRepairDO> getAdminAppMapper(Integer wrapResult,Long eqpId,List<Long> factoryEqpIds,
                                                                  LocalDateTime startTime,LocalDateTime endTime,String processInstanceId){
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .selectAll(BpmDeviceRepairDO.class)
                .distinct()
                .eq(BpmDeviceRepairDO::getWrapResult, wrapResult)
                .eqIfAbsent(BpmDeviceRepairDO::getProcessInstanceId,processInstanceId)
                .innerJoin(BpmDeviceRepairModuleRelationDO.class,
                        BpmDeviceRepairModuleRelationDO::getDeviceRepairId,
                        BpmDeviceRepairDO::getId)
                .eqIfAbsent(BpmDeviceRepairModuleRelationDO::getEqpId, eqpId)
                .geIfAbsent(BpmDeviceRepairDO::getCreateTime,startTime)
                .leIfAbsent(BpmDeviceRepairDO::getCreateTime,endTime)
                .orderByDesc(BpmDeviceRepairDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceRepairModuleRelationDO::getEqpId,factoryEqpIds);
        }
        return wrapper;
    }


    default List<BpmDeviceRepairDO> selectWebMyAll(Integer wrapResult,
                                                   Set<Long> processTreeIds,Boolean displayFlag) {

        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .select(BpmDeviceRepairDO::getId)
                .distinct()
                .eq(BpmDeviceRepairDO::getWrapResult, wrapResult)
                .in(BpmDeviceRepairDO::getBpmProcessTreeId, processTreeIds)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceRepairDO::getProcessInstanceId)
                .eqIfAbsent(BpmDeviceRepairDO::getDisplayFlag,displayFlag)
                .orderByDesc(BpmDeviceRepairDO::getId);
        return selectJoinList(BpmDeviceRepairDO.class, wrapper);
    }


    default Long selectAppMyAllNew(Long eqpId, Integer wrapResult, boolean completeFlag,List<Long> factoryEqpIds) {

        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = getAppFilterMapper(wrapResult,  eqpId, completeFlag,
                factoryEqpIds,null,null,null);
        wrapper.select(BpmDeviceRepairDO::getId);
        return (long)selectJoinList(BpmDeviceRepairDO.class,wrapper).size();
    }


    default List<BpmDeviceRepairDO> selectAdminWebMyAll(Integer wrapResult, Set<Long> processTreeIds,Boolean displayFlag) {
        LambdaQueryWrapperX<BpmDeviceRepairDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eq(BpmDeviceRepairDO::getWrapResult, wrapResult)
                .in(BpmDeviceRepairDO::getBpmProcessTreeId, processTreeIds)
                .orderByDesc(BpmDeviceRepairDO::getId)
                .eqIfPresent(BpmDeviceRepairDO::getDisplayFlag,displayFlag)
                .select(BpmDeviceRepairDO::getId);
        return selectList(wrapper);
    }


    default Long selectAdminAppMyAllNew(Long eqpId, Integer wrapResult,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = getAdminAppMapper(wrapResult, eqpId, factoryEqpIds,null,null,null);
        return (long)selectList(wrapper).size();
    }

    default List<BpmDeviceRepairDO> selectList(BpmDeviceRepairExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmDeviceRepairDO>()
                .eqIfPresent(BpmDeviceRepairDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(BpmDeviceRepairDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmDeviceRepairDO::getUserId, reqVO.getUserId())
                .eqIfPresent(BpmDeviceRepairDO::getType, reqVO.getType())
                .eqIfPresent(BpmDeviceRepairDO::getReason, reqVO.getReason())
                .eqIfPresent(BpmDeviceRepairDO::getResult, reqVO.getResult())
                .eqIfPresent(BpmDeviceRepairDO::getWrapResult, reqVO.getWrapResult())
                .orderByDesc(BpmDeviceRepairDO::getId));
    }


    List<BpmDeviceRepairEqpIdVO> selectCompletedList(@Param("treeId") Long treeId, @Param("wrapResult") Integer wrapResult,@Param("eqpId") Long eqpId);

    default BpmDeviceRepairDO selectLastLimitOne(Long eqpId){
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .select(BpmDeviceRepairDO::getId)
                .innerJoin(BpmDeviceRepairModuleRelationDO.class,
                        BpmDeviceRepairModuleRelationDO::getDeviceRepairId,
                        BpmDeviceRepairDO::getId)
                .eqIfAbsent(BpmDeviceRepairModuleRelationDO::getEqpId, eqpId)
                .eq(BpmDeviceRepairDO::getWrapResult, BpmPmsWrapperEnum.已接单.getId())
                .orderByDesc(BpmDeviceRepairDO::getId)
                .last("limit 1");
        return selectOne(wrapper);
    }

    default Page<BpmDeviceRepairDO> getPageByEqpId(BpmDeviceRepairPageReqVO vo){
        MPJLambdaWrapper<BpmDeviceRepairDO> wrapper = JoinWrappers.lambda(BpmDeviceRepairDO.class)
                .innerJoin(BpmDeviceRepairModuleRelationDO.class,
                        BpmDeviceRepairModuleRelationDO::getDeviceRepairId,
                        BpmDeviceRepairDO::getId)
                .orderByDesc(BpmDeviceRepairDO::getCreateTime)
                .eq(BpmDeviceRepairModuleRelationDO::getEqpId,vo.getEqpId())
                .geIfAbsent(BpmDeviceRepairDO::getCreateTime,vo.getStartTime())
                .leIfAbsent(BpmDeviceRepairDO::getCreateTime,vo.getEndTime());
        return selectJoinPage(new Page<>(vo.getPageNo(), vo.getPageSize()), BpmDeviceRepairDO.class, wrapper);

    }

    @Update("update ACT_HI_TASKINST set START_TIME_ = #{createTime} , END_TIME_= #{endTime} ,DURATION_ = #{duration} where PROC_INST_ID_ = #{processInstanceId}  and NAME_ = #{taskName}")
    void updateActHiTaskInst(@Param("processInstanceId") String processInstanceId, @Param("taskName") String taskName,
                             @Param("createTime") LocalDateTime createTime, @Param("endTime") LocalDateTime endTime,
                             @Param("duration") long duration);
}
