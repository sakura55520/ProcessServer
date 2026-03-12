package com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mybatis.core.dataobject.BaseDO;
import com.cczn.pms.framework.mybatis.core.mapper.BaseMapperX;
import com.cczn.pms.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.BpmDeviceCheckExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.BpmDeviceCheckPageReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.cczn.pms.module.bpm.enums.definition.BpmPmsWrapperEnum;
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
public interface BpmDeviceCheckMapper extends BaseMapperX<BpmDeviceCheckDO> {

    default List<BpmDeviceCheckDO> selectByInstance(String instanceId) {
        LambdaQueryWrapperX<BpmDeviceCheckDO> wrapper = new LambdaQueryWrapperX<BpmDeviceCheckDO>()
                .eqIfPresent(BpmDeviceCheckDO::getProcessInstanceId, instanceId);
        return selectList(wrapper);
    }

    default PageResult<BpmDeviceCheckDO> selectEqpPage(BpmDeviceCheckPageReqVO reqVO) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .selectAll(BpmDeviceCheckDO.class)
                .distinct()
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceCheckDO::getProcessInstanceId)
                .eq(BpmDeviceCheckModuleRelationDO::getEqpId, reqVO.getEqpId())
                .eqIfAbsent(BpmDeviceCheckDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceCheckDO::getCreateTime);
        Page<BpmDeviceCheckDO> recordPage = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), BpmDeviceCheckDO.class, wrapper);
        PageResult<BpmDeviceCheckDO> result = new PageResult<>();
        result.setList(recordPage.getRecords());
        result.setTotal(recordPage.getTotal());
        return result;
    }

    default PageResult<BpmDeviceCheckDO> selectPage(BpmDeviceCheckPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BpmDeviceCheckDO>()
                .eqIfPresent(BpmDeviceCheckDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(BpmDeviceCheckDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmDeviceCheckDO::getUserId, reqVO.getUserId())
                .eqIfPresent(BpmDeviceCheckDO::getType, reqVO.getType())
                .eqIfPresent(BpmDeviceCheckDO::getReason, reqVO.getReason())
                .eqIfPresent(BpmDeviceCheckDO::getResult, reqVO.getResult())
                .eqIfPresent(BpmDeviceCheckDO::getWrapResult, reqVO.getWrapResult())
                .orderByDesc(BpmDeviceCheckDO::getId));
    }

    default IPage<BpmDeviceCheckDO> selectAppPage(BpmDeviceCheckPageReqVO reqVO, Integer wrapResult,
                                                  boolean completeFlag,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = getAppFilterMapper(reqVO.getEqpId(), wrapResult, completeFlag,
                factoryEqpIds,reqVO.getStartTime(),reqVO.getEndTime(),reqVO.getProcessInstanceId());
        // 先查出所有id再去查对应记录数据
        Page<BpmDeviceCheckDO> result = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()),BpmDeviceCheckDO.class, wrapper);
        List<Long> ids = result.getRecords().stream().map(BpmDeviceCheckDO::getId).collect(Collectors.toList());
        // 反查记录
        if (CollUtil.isNotEmpty(ids)){
            List<BpmDeviceCheckDO> records =  selectList(new LambdaQueryWrapperX<BpmDeviceCheckDO>()
                    .in(BpmDeviceCheckDO::getId,ids).orderByDesc(BaseDO::getCreateTime));
            result.setRecords(records);
        }
        return result;
    }

    default MPJLambdaWrapper<BpmDeviceCheckDO> getAppFilterMapper(Long eqpId, Integer wrapResult, boolean completeFlag,
                                                                  List<Long> factoryEqpIds,
                                                                  LocalDateTime startTime,LocalDateTime endTime,String processInstanceId){
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .select(BpmDeviceCheckDO::getId)
                .distinct()
                .eq(BpmDeviceCheckDO::getWrapResult, wrapResult)
                .eqIfAbsent(BpmDeviceCheckDO::getProcessInstanceId, processInstanceId)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceCheckDO::getProcessInstanceId)
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .eqIfAbsent(BpmDeviceCheckModuleRelationDO::getEqpId, eqpId)
                .geIfAbsent(BpmDeviceCheckDO::getCreateTime,startTime)
                .leIfAbsent(BpmDeviceCheckDO::getCreateTime,endTime)
                .orderByDesc(BpmDeviceCheckDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceCheckModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (completeFlag){
            wrapper.ge(BpmDeviceCheckDO::getEndTime, LocalDateTimeUtil.beginOfDay(LocalDateTime.now()))
                    .le(BpmDeviceCheckDO::getEndTime, LocalDateTimeUtil.endOfDay(LocalDateTime.now()));
        }

        return wrapper;
    }

    default IPage<BpmDeviceCheckDO> selectWebPage(BpmDeviceCheckPageReqVO reqVO, Integer wrapResult, Set<Long> treeIds,
                                                  List<Long> factoryEqpIds,Long userId,Set<Long> relationIds,Boolean checkAbnormal) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .select(BpmDeviceCheckDO::getId)
                .distinct()
                .eq(BpmDeviceCheckDO::getWrapResult, wrapResult)
                .like(BpmDeviceCheckDO::getReason, reqVO.getReason())
                .in(BpmDeviceCheckDO::getBpmProcessTreeId, treeIds)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceCheckDO::getProcessInstanceId)
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .geIfAbsent(BpmDeviceCheckDO::getCreateTime, CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[0] : null)
                .leIfAbsent(BpmDeviceCheckDO::getCreateTime,CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[1] : null)
                .eqIfAbsent(BpmDeviceCheckDO::getProcessInstanceId,reqVO.getProcessInstanceId())
                .eqIfAbsent(BpmDeviceCheckDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceCheckDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceCheckModuleRelationDO::getEqpId,factoryEqpIds);
        }
        // 只查自己参与的工单
        if (reqVO.getOnlySelfFlag()){
            wrapper.eq(ProcessInstanceUserRelationDO::getUserId,userId);
        }
        if (StrUtil.isNotBlank(reqVO.getDirector())){
            wrapper.like(BpmDeviceCheckDO::getDirector, reqVO.getDirector());
        }
        if (CollUtil.isNotEmpty(relationIds)){
            if (checkAbnormal){
                wrapper.in(BpmDeviceCheckDO::getId,relationIds);
            }else {
                wrapper.notIn(BpmDeviceCheckDO::getId,relationIds);
            }
        }
        // 先查出所有id再去查对应记录数据
        Page<BpmDeviceCheckDO> result = selectJoinPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()),BpmDeviceCheckDO.class, wrapper);

        List<Long> ids = result.getRecords().stream().map(BpmDeviceCheckDO::getId).collect(Collectors.toList());
        // 反查记录
        if (CollUtil.isNotEmpty(ids)){
            List<BpmDeviceCheckDO> records = selectList(new LambdaQueryWrapperX<BpmDeviceCheckDO>()
                    .in(BpmDeviceCheckDO::getId,ids).orderByDesc(BaseDO::getCreateTime));
            result.setRecords(records);
        }
        return result;
    }

    default IPage<BpmDeviceCheckDO> selectAdminWebPage(BpmDeviceCheckPageReqVO reqVO, Integer wrapResult, Set<Long> treeIds,
                                                       List<Long> factoryEqpIds,Set<Long> relationIds,Boolean checkAbnormal) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .selectAll(BpmDeviceCheckDO.class)
                .distinct()
                .eq(BpmDeviceCheckDO::getWrapResult, wrapResult)
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .eqIfAbsent(BpmDeviceCheckModuleRelationDO::getEqpId,
                        reqVO.getEqpId())
                .like(BpmDeviceCheckDO::getReason, reqVO.getReason())
                .in(BpmDeviceCheckDO::getBpmProcessTreeId, treeIds)
                .geIfAbsent(BpmDeviceCheckDO::getCreateTime, CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[0] : null)
                .leIfAbsent(BpmDeviceCheckDO::getCreateTime,CollUtil.size(reqVO.getCreateTime()) == 2 ? reqVO.getCreateTime()[1] : null)
                .eqIfAbsent(BpmDeviceCheckDO::getProcessInstanceId,reqVO.getProcessInstanceId())
                .eqIfAbsent(BpmDeviceCheckDO::getDisplayFlag,reqVO.getDisplayFlag())
                .orderByDesc(BpmDeviceCheckDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceCheckModuleRelationDO::getEqpId,factoryEqpIds);
        }
        if (StrUtil.isNotBlank(reqVO.getDirector())){
            wrapper.like(BpmDeviceCheckDO::getDirector, reqVO.getDirector());
        }
        if (CollUtil.isNotEmpty(relationIds)){
            if (checkAbnormal){
                wrapper.in(BpmDeviceCheckDO::getId,relationIds);
            }else {
                wrapper.notIn(BpmDeviceCheckDO::getId,relationIds);
            }
        }
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }

    default IPage<BpmDeviceCheckDO> selectAdminAppPage(BpmDeviceCheckPageReqVO reqVO, Integer wrapResult,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = getAdminAppMapper(reqVO.getEqpId(), wrapResult, factoryEqpIds,
                reqVO.getStartTime(),reqVO.getEndTime(), reqVO.getProcessInstanceId());
        return selectPage(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), wrapper);
    }
    default MPJLambdaWrapper<BpmDeviceCheckDO> getAdminAppMapper(Long eqpId, Integer wrapResult,List<Long> factoryEqpIds,
                                                                 LocalDateTime startTime,LocalDateTime endTime,String processInstanceId){
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .selectAll(BpmDeviceCheckDO.class)
                .distinct()
                .eq(BpmDeviceCheckDO::getWrapResult, wrapResult)
                .eqIfAbsent(BpmDeviceCheckDO::getProcessInstanceId, processInstanceId)
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .eqIfAbsent(BpmDeviceCheckModuleRelationDO::getEqpId, eqpId)
                .geIfAbsent(BpmDeviceCheckDO::getCreateTime,startTime)
                .leIfAbsent(BpmDeviceCheckDO::getCreateTime,endTime)
                .orderByDesc(BpmDeviceCheckDO::getCreateTime);
        if (CollUtil.isNotEmpty(factoryEqpIds)){
            wrapper.in(BpmDeviceCheckModuleRelationDO::getEqpId,factoryEqpIds);
        }
        return wrapper;
    }


    default List<BpmDeviceCheckDO> selectWebMyAll(Integer wrapResult,
                                                  Set<Long> processTreeIds,Boolean displayFlag) {

        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .select(BpmDeviceCheckDO::getId)
                .distinct()
                .eqIfAbsent(BpmDeviceCheckDO::getDisplayFlag,displayFlag)
                .eq(BpmDeviceCheckDO::getWrapResult, wrapResult)
                .in(BpmDeviceCheckDO::getBpmProcessTreeId, processTreeIds)
                .innerJoin(ProcessInstanceUserRelationDO.class,
                        ProcessInstanceUserRelationDO::getProcessInstanceId,
                        BpmDeviceCheckDO::getProcessInstanceId)
                .orderByDesc(BpmDeviceCheckDO::getId);
        return selectJoinList(BpmDeviceCheckDO.class, wrapper);
    }


    default Long selectAppMyAllNew(Long eqpId, Integer wrapResult,
                                   boolean completeFlag,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = getAppFilterMapper(eqpId, wrapResult, completeFlag,
                factoryEqpIds,null,null,null);
        return (long)selectJoinList(BpmDeviceCheckDO.class,wrapper).size();
    }


    default List<BpmDeviceCheckDO> selectAdminWebMyAll(Integer wrapResult, Set<Long> processTreeIds,Boolean displayFlag) {
        LambdaQueryWrapperX<BpmDeviceCheckDO> wrapper = new LambdaQueryWrapperX<>();
        wrapper.eqIfPresent(BpmDeviceCheckDO::getDisplayFlag,displayFlag)
                .eq(BpmDeviceCheckDO::getWrapResult, wrapResult)
                .in(BpmDeviceCheckDO::getBpmProcessTreeId, processTreeIds)
                .orderByDesc(BpmDeviceCheckDO::getId)
                .select(BpmDeviceCheckDO::getId);
        return selectList(wrapper);
    }


    default Long selectAdminAppMyAllNew(Long eqpId, Integer wrapResult,List<Long> factoryEqpIds) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = getAdminAppMapper(eqpId, wrapResult, factoryEqpIds,null,null,null);
        return (long)selectList(wrapper).size();
    }

    default List<BpmDeviceCheckDO> selectList(BpmDeviceCheckExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BpmDeviceCheckDO>()
                .eqIfPresent(BpmDeviceCheckDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .betweenIfPresent(BpmDeviceCheckDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BpmDeviceCheckDO::getUserId, reqVO.getUserId())
                .eqIfPresent(BpmDeviceCheckDO::getType, reqVO.getType())
                .eqIfPresent(BpmDeviceCheckDO::getReason, reqVO.getReason())
                .eqIfPresent(BpmDeviceCheckDO::getResult, reqVO.getResult())
                .eqIfPresent(BpmDeviceCheckDO::getWrapResult, reqVO.getWrapResult())
                .orderByDesc(BpmDeviceCheckDO::getId));
    }


    /**
     * 获取当前设备下次开炉点检的时间 间隔12小时
     *
     * @return
     */
    default LocalDateTime selectLastLimitOne(Long eqpId) {
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .select(BpmDeviceCheckDO::getEndTime)
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .orderByDesc(BpmDeviceCheckDO::getEndTime)
                .eq(BpmDeviceCheckDO::getWrapResult, BpmPmsWrapperEnum.已完成.getId())
                .eq(BpmDeviceCheckModuleRelationDO::getCheckType,1)
                .eq(BpmDeviceCheckModuleRelationDO::getEqpId,eqpId);

        List<BpmDeviceCheckDO> list = selectList(wrapper);
        if (!list.isEmpty()) {
            if (Objects.nonNull(list.get(0).getEndTime())) {
                return list.get(0).getEndTime().plusHours(12);
            }
        }
        return null;
    }

    default List<BpmDeviceCheckDO> getByEqpId(Long eqpId){
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .orderByDesc(BpmDeviceCheckDO::getCreateTime)
                .eq(BpmDeviceCheckModuleRelationDO::getEqpId,eqpId);
        return selectList(wrapper);
    }


    @Update("update ACT_HI_TASKINST set START_TIME_ = #{createTime} , END_TIME_= #{endTime} ,DURATION_ = #{duration} where PROC_INST_ID_ = #{processInstanceId}  and NAME_ = #{taskName}")
     void updateActHiTaskInst(@Param("processInstanceId") String processInstanceId, @Param("taskName") String taskName,
                                     @Param("createTime") LocalDateTime createTime, @Param("endTime") LocalDateTime endTime,
                              @Param("duration") long duration);

    default Page<BpmDeviceCheckDO> getPageByEqpId(BpmDeviceCheckPageReqVO vo){
        MPJLambdaWrapper<BpmDeviceCheckDO> wrapper = JoinWrappers.lambda(BpmDeviceCheckDO.class)
                .innerJoin(BpmDeviceCheckModuleRelationDO.class,
                        BpmDeviceCheckModuleRelationDO::getDeviceCheckId,
                        BpmDeviceCheckDO::getId)
                .orderByDesc(BpmDeviceCheckDO::getCreateTime)
                .eq(BpmDeviceCheckModuleRelationDO::getEqpId,vo.getEqpId())
                .geIfAbsent(BpmDeviceCheckDO::getCreateTime,vo.getStartTime())
                .leIfAbsent(BpmDeviceCheckDO::getCreateTime,vo.getEndTime());
        return selectJoinPage(new Page<>(vo.getPageNo(), vo.getPageSize()), BpmDeviceCheckDO.class, wrapper);
    }

}
