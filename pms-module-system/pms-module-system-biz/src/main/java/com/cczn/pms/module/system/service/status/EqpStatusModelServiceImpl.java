package com.cczn.pms.module.system.service.status;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.system.controller.admin.status.vo.*;
import com.cczn.pms.module.system.convert.status.EqpStatusDefinitionConvert;
import com.cczn.pms.module.system.convert.status.EqpStatusModelConvert;
import com.cczn.pms.module.system.convert.status.EqpStatusMutexConvert;
import com.cczn.pms.module.system.convert.status.EqpStatusRelationConvert;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.eqp.ReportEqpStatusDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusDefinitionDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusModelDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusMutexDO;
import com.cczn.pms.module.system.dal.dataobject.status.EqpStatusRelationDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.eqp.ReportEqpStatusMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusDefinitionMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusModelMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusMutexMapper;
import com.cczn.pms.module.system.dal.mysql.status.EqpStatusRelationMapper;
import com.cczn.pms.module.system.service.SyncService;
import com.cczn.pms.module.system.service.dict.DictDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.system.enums.ErrorCodeConstants.*;

/**
 * 设备状态模型 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
@Slf4j
public class EqpStatusModelServiceImpl implements EqpStatusModelService {

    @Resource
    private EqpStatusModelMapper eqpStatusModelMapper;

    @Resource
    private EqpStatusRelationMapper eqpStatusRelationMapper;

    @Resource
    private EqpStatusDefinitionMapper eqpStatusDefinitionMapper;

    @Resource
    private EqpStatusMutexMapper eqpStatusMutexMapper;

    @Resource
    private ReportEqpStatusMapper reportEqpStatusMapper;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private DictDataService dictDataService;

    @Resource
    private SyncService syncService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEqpStatusModel(EqpStatusModelCreateReqVO createReqVO) {
        // 插入
        EqpStatusModelDO eqpStatusModel = EqpStatusModelConvert.INSTANCE.convert(createReqVO);
        eqpStatusModelMapper.insert(eqpStatusModel);

        // 创建相关数据
        createData(eqpStatusModel.getId(),createReqVO.getEqpList(),createReqVO.getDefinitionList(),createReqVO.getMutexList());

        return eqpStatusModel.getId();
    }

    /**
     * 创建模型相关数据
     * @param statusModelId
     * @param list1
     * @param list2
     * @param list3
     */
    private void createData(Long statusModelId, List<EqpStatusRelationCreateReqVO> list1,
                            List<EqpStatusDefinitionCreateReqVO> list2,List<EqpStatusMutexCreateReqVO> list3){
        // 关联设备
        List<EqpStatusRelationDO> relationList = EqpStatusRelationConvert.INSTANCE.convertList03(list1);
        relationList.forEach(o->o.setStatusModelId(statusModelId));
        eqpStatusRelationMapper.insertBatch(relationList);

        // 状态定义
        List<EqpStatusDefinitionDO> definitionList = EqpStatusDefinitionConvert.INSTANCE.convertList01(list2);
        definitionList.forEach(o->o.setStatusModelId(statusModelId));
        eqpStatusDefinitionMapper.insertBatch(definitionList);

        // <状态定义名，状态定义主键id>
        Map<String, Long> name_id = definitionList.stream().collect(
                Collectors.toMap(EqpStatusDefinitionDO::getStatusName, EqpStatusDefinitionDO::getId,(o1,o2)->o1));

        // 互斥配置
        List<EqpStatusMutexDO> mutexList = EqpStatusMutexConvert.INSTANCE.convertList01(list3);
        // 过滤掉无效的互斥数据
        mutexList.removeIf(o-> StrUtil.isBlank(o.getStatusFromName()) || StrUtil.isBlank(o.getStatusToName())
                || Objects.isNull(name_id.get(o.getStatusFromName())) || Objects.isNull(name_id.get(o.getStatusToName())));

        mutexList.forEach(o->{
            o.setStatusModelId(statusModelId);
            o.setStatusFromId(name_id.get(o.getStatusFromName()));
            o.setStatusToId(name_id.get(o.getStatusToName()));
        });
        eqpStatusMutexMapper.insertBatch(mutexList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEqpStatusModel(EqpStatusModelUpdateReqVO updateReqVO) {
        // 校验存在
        Long statusModelId = updateReqVO.getId();
        validateEqpStatusModelExists(statusModelId);
        // 更新
        EqpStatusModelDO updateObj = EqpStatusModelConvert.INSTANCE.convert(updateReqVO);

        // 删除原有关联
        deleteEqpRelation(statusModelId);
        deleteDefinition(statusModelId);
        deleteMutex(statusModelId);

        // 重新新增关联
        createData(statusModelId,updateReqVO.getEqpList(),updateReqVO.getDefinitionList(),updateReqVO.getMutexList());

        eqpStatusModelMapper.updateById(updateObj);
    }

    /**
     * 删除与设备关联
     * @param statusModelId
     */
    private void deleteEqpRelation(Long statusModelId){
        eqpStatusRelationMapper.deleteByStatusModelId(statusModelId);
    }

    /**
     * 根据modelId删定义
     * @param statusModelId
     */
    private void deleteDefinition(Long statusModelId){
        eqpStatusDefinitionMapper.deleteByStatusModelId(statusModelId);
    }

    /**
     * 根据modelId删互斥配置
     * @param statusModelId
     */
    private void deleteMutex(Long statusModelId){
        eqpStatusMutexMapper.deleteByStatusModelId(statusModelId);
    }

    @Override
    public void deleteEqpStatusModel(Long id) {
        // 校验存在
        validateEqpStatusModelExists(id);
        // 删除
        eqpStatusModelMapper.deleteById(id);

        // 删除关联
        deleteEqpRelation(id);
        deleteDefinition(id);
        deleteMutex(id);
    }

    private void validateEqpStatusModelExists(Long id) {
        if (eqpStatusModelMapper.selectById(id) == null) {
            throw exception(EQP_STATUS_MODEL_NOT_EXISTS);
        }
    }

    @Override
    public EqpStatusModelRespVO getEqpStatusModel(Long id) {
        EqpStatusModelRespVO res = EqpStatusModelConvert.INSTANCE.convert(eqpStatusModelMapper.selectById(id));
        // 关联设备
        setEqpList(res);
        // 关联定义
        setDefinitionList(res);
        // 关联互斥配置
        setMutexList(res);
        return res;
    }

    private void setEqpList(EqpStatusModelRespVO vo){
        List<EqpStatusRelationRespVO> eqpList = EqpStatusRelationConvert.INSTANCE.convertList(
                eqpStatusRelationMapper.selectList(new EqpStatusRelationBaseVO().setStatusModelId(vo.getId())));
        vo.setEqpList(eqpList);
    }

    private void setDefinitionList(EqpStatusModelRespVO vo){
        List<EqpStatusDefinitionRespVO> definitionList = EqpStatusDefinitionConvert.INSTANCE.convertList(
                eqpStatusDefinitionMapper.selectList(new EqpStatusDefinitionBaseVO().setStatusModelId(vo.getId())));
        vo.setDefinitionList(definitionList);
    }

    private void setMutexList(EqpStatusModelRespVO vo){
        List<EqpStatusMutexRespVO> mutexList = EqpStatusMutexConvert.INSTANCE.convertList(
                eqpStatusMutexMapper.selectList(new EqpStatusMutexBaseVO().setStatusModelId(vo.getId())));
        vo.setMutexList(mutexList);
    }


    @Override
    public PageResult<EqpStatusModelRespVO> getEqpStatusModelPage(EqpStatusModelPageReqVO pageReqVO) {
        PageResult<EqpStatusModelRespVO> res = EqpStatusModelConvert.INSTANCE.convertPage(eqpStatusModelMapper.selectPage(pageReqVO));
        res.getList().forEach(this::setEqpList);
        return res;
    }



    @Override
    public List<EqpStatusDefinitionRespVO> getDefinition(Long eqpId) {
        EqpStatusModelDO model = eqpStatusModelMapper.selectByEqpId(eqpId);
        if (Objects.isNull(model)){
            throw exception(EQP_STATUS_MODEL_NOT_BIND);
        }
        return EqpStatusDefinitionConvert.INSTANCE.convertList(eqpStatusDefinitionMapper.selectList(
                new EqpStatusDefinitionBaseVO().setStatusModelId(model.getId())));
    }

    @Override
    public Boolean changeStatusByLogic(Long eqpId, String logic) {
        log.info("---------eqpId:【{}】设备状态更新，逻辑【{}】 -----------",eqpId,logic);
        EqpStatusModelDO model = eqpStatusModelMapper.selectByEqpId(eqpId);
        if (Objects.isNull(model)){
            log.info("---------eqpId:【{}】设备状态更新，逻辑【{}】，未找到对应设备状态模板，结束 -----------",eqpId,logic);
            throw exception(EQP_STATUS_MODEL_NOT_BIND);
        }
        // 状态定义
        EqpStatusDefinitionDO definitionDO = eqpStatusDefinitionMapper.selectByModelIdAndLogic(model.getId(), logic);
        if (Objects.isNull(definitionDO)){
            log.info("---------eqpId:【{}】设备状态更新，逻辑【{}】，未找到对应设备状态模板，结束 -----------",eqpId,logic);
            throw exception(EQP_STATUS_DEFINITION_NOT_EXISTS);
        }
        String status = definitionDO.getStatusName();
        // 如果不存在 直接更新 否则判断互斥配置
        ReportEqpStatusDO eqpStatus = reportEqpStatusMapper.selectByEqpId(eqpId);
        if (Objects.isNull(eqpStatus)){
            log.info("---------eqpId:【{}】设备状态更新，【{}】，未找到记录，直接新增----------",eqpId,status);
            eqpStatus = new ReportEqpStatusDO();
            EqpDO eqpDO = eqpMapper.selectById(eqpId);
            if (Objects.nonNull(eqpDO)){
                eqpStatus.setEqpId(eqpDO.getId());
                eqpStatus.setEqpName(eqpDO.getEqpName());
                eqpStatus.setCategory(eqpDO.getCategory());
                eqpStatus.setTreeId(eqpDO.getTreeId());
                eqpStatus.setStatus(status);
                reportEqpStatusMapper.insert(eqpStatus);
                log.info("---------eqpId:【{}】设备状态更新，【{}】，完成----------",eqpId,status);
            }
        }else {
            log.info("---------eqpId:【{}】设备状态更新，【{}】，当前状态：【{}】----------",eqpId,status,eqpStatus.getStatus());
            EqpStatusMutexBaseVO condition = new EqpStatusMutexBaseVO();
            condition.setStatusModelId(model.getId());
            condition.setStatusFromName(eqpStatus.getStatus());
            condition.setStatusToName(status);
            List<EqpStatusMutexDO> mutexList = eqpStatusMutexMapper.selectList(condition);
            if (CollUtil.isEmpty(mutexList)){
                log.info("---------eqpId:【{}】设备状态更新，【{}】，未找到statusModelId:【{}】,fromName:【{}】，toName:【{}】的记录----------",
                        eqpId,status,model.getId(),eqpStatus.getStatus(),status);
                throw exception(EQP_STATUS_MUTEX_NOT_EXISTS,eqpStatus.getStatus(),status);
            }
            // 状态变更配置
            EqpStatusMutexDO config = mutexList.get(0);
            log.info("---------eqpId:【{}】设备状态更新，【{}】，互斥配置：【{}】----------",eqpId,status,config.getEnabled());
            //
            if (config.getEnabled()){
                eqpStatus.setStatus(status);
                reportEqpStatusMapper.updateById(eqpStatus);
                log.info("---------eqpId:【{}】设备状态更新，【{}】，完成----------",eqpId,status);
            }else {
                throw exception(STATUS_MUTEX,eqpStatus.getStatus(),status);
            }
        }
        return true;
    }

    @Override
    public Boolean changeStatus(Long eqpId, String logic) {
        Boolean res = changeStatusByLogic(eqpId, logic);
        if (res){
            // api通知mes
            syncService.noticeMesApi(eqpId,logic);
        }
        return res;
    }
}
