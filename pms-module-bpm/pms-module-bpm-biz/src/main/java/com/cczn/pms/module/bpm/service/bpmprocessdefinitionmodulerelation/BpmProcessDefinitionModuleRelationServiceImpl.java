package com.cczn.pms.module.bpm.service.bpmprocessdefinitionmodulerelation;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.convert.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationConvert;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 流程定义 和设备（腔室）关联 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class BpmProcessDefinitionModuleRelationServiceImpl implements BpmProcessDefinitionModuleRelationService {

    @Resource
    private BpmProcessDefinitionModuleRelationMapper processDefinitionModuleRelationMapper;

    @Override
    public Long createProcessDefinitionModuleRelation(BpmProcessDefinitionModuleRelationCreateReqVO createReqVO) {
        // 插入
        BpmProcessDefinitionModuleRelationDO processDefinitionModuleRelation = BpmProcessDefinitionModuleRelationConvert.INSTANCE.convert(createReqVO);
        processDefinitionModuleRelationMapper.insert(processDefinitionModuleRelation);
        // 返回
        return processDefinitionModuleRelation.getId();
    }

    @Override
    public void updateProcessDefinitionModuleRelation(BpmProcessDefinitionModuleRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateProcessDefinitionModuleRelationExists(updateReqVO.getId());
        // 更新
        BpmProcessDefinitionModuleRelationDO updateObj = BpmProcessDefinitionModuleRelationConvert.INSTANCE.convert(updateReqVO);
        processDefinitionModuleRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteProcessDefinitionModuleRelation(Long id) {
        // 校验存在
        validateProcessDefinitionModuleRelationExists(id);
        // 删除
        processDefinitionModuleRelationMapper.deleteById(id);
    }

    private void validateProcessDefinitionModuleRelationExists(Long id) {
        if (processDefinitionModuleRelationMapper.selectById(id) == null) {
            throw exception(PROCESS_DEFINITION_MODULE_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public BpmProcessDefinitionModuleRelationDO getProcessDefinitionModuleRelation(Long id) {
        return processDefinitionModuleRelationMapper.selectById(id);
    }

    @Override
    public List<BpmProcessDefinitionModuleRelationDO> getProcessDefinitionModuleRelationList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return processDefinitionModuleRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<BpmProcessDefinitionModuleRelationDO> getProcessDefinitionModuleRelationPage(BpmProcessDefinitionModuleRelationPageReqVO pageReqVO) {
        return processDefinitionModuleRelationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<BpmProcessDefinitionModuleRelationDO> getProcessDefinitionModuleRelationList(BpmProcessDefinitionModuleRelationExportReqVO exportReqVO) {
        return processDefinitionModuleRelationMapper.selectList(exportReqVO);
    }

}
