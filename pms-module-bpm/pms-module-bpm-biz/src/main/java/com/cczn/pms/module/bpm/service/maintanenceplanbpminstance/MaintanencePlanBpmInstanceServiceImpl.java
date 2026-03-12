package com.cczn.pms.module.bpm.service.maintanenceplanbpminstance;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.convert.maintanenceplanbpminstance.MaintanencePlanBpmInstanceConvert;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanbpminstance.MaintanencePlanBpmInstanceMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 保养计划-流程实例关联 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class MaintanencePlanBpmInstanceServiceImpl implements MaintanencePlanBpmInstanceService {

    @Resource
    private MaintanencePlanBpmInstanceMapper maintanencePlanBpmInstanceMapper;

    @Override
    public Long createMaintanencePlanBpmInstance(MaintanencePlanBpmInstanceCreateReqVO createReqVO) {
        // 插入
        MaintanencePlanBpmInstanceDO maintanencePlanBpmInstance = MaintanencePlanBpmInstanceConvert.INSTANCE.convert(createReqVO);
        maintanencePlanBpmInstanceMapper.insert(maintanencePlanBpmInstance);
        // 返回
        return maintanencePlanBpmInstance.getId();
    }

    @Override
    public void updateMaintanencePlanBpmInstance(MaintanencePlanBpmInstanceUpdateReqVO updateReqVO) {
        // 校验存在
        validateMaintanencePlanBpmInstanceExists(updateReqVO.getId());
        // 更新
        MaintanencePlanBpmInstanceDO updateObj = MaintanencePlanBpmInstanceConvert.INSTANCE.convert(updateReqVO);
        maintanencePlanBpmInstanceMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaintanencePlanBpmInstance(Long id) {
        // 校验存在
        validateMaintanencePlanBpmInstanceExists(id);
        // 删除
        maintanencePlanBpmInstanceMapper.deleteById(id);
    }

    private void validateMaintanencePlanBpmInstanceExists(Long id) {
        if (maintanencePlanBpmInstanceMapper.selectById(id) == null) {
            throw exception(MAINTANENCE_PLAN_BPM_INSTANCE_NOT_EXISTS);
        }
    }

    @Override
    public MaintanencePlanBpmInstanceDO getMaintanencePlanBpmInstance(Long id) {
        return maintanencePlanBpmInstanceMapper.selectById(id);
    }

    @Override
    public List<MaintanencePlanBpmInstanceDO> getMaintanencePlanBpmInstanceList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return maintanencePlanBpmInstanceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<MaintanencePlanBpmInstanceDO> getMaintanencePlanBpmInstancePage(MaintanencePlanBpmInstancePageReqVO pageReqVO) {
        return maintanencePlanBpmInstanceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MaintanencePlanBpmInstanceDO> getMaintanencePlanBpmInstanceList(MaintanencePlanBpmInstanceExportReqVO exportReqVO) {
        return maintanencePlanBpmInstanceMapper.selectList(exportReqVO);
    }

}
