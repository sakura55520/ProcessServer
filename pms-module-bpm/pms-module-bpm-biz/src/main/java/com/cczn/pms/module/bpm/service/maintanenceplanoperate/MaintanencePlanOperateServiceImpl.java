package com.cczn.pms.module.bpm.service.maintanenceplanoperate;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplanoperate.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanoperate.MaintanencePlanOperateDO;
import com.cczn.pms.framework.common.pojo.PageResult;

import com.cczn.pms.module.bpm.convert.maintanenceplanoperate.MaintanencePlanOperateConvert;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanoperate.MaintanencePlanOperateMapper;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;

/**
 * 保养计划历史操作 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class MaintanencePlanOperateServiceImpl implements MaintanencePlanOperateService {

    @Resource
    private MaintanencePlanOperateMapper maintanencePlanOperateMapper;

    @Override
    public Long createMaintanencePlanOperate(MaintanencePlanOperateCreateReqVO createReqVO) {
        // 插入
        MaintanencePlanOperateDO maintanencePlanOperate = MaintanencePlanOperateConvert.INSTANCE.convert(createReqVO);
        maintanencePlanOperateMapper.insert(maintanencePlanOperate);
        // 返回
        return maintanencePlanOperate.getId();
    }

    @Override
    public void updateMaintanencePlanOperate(MaintanencePlanOperateUpdateReqVO updateReqVO) {
        // 校验存在
        validateMaintanencePlanOperateExists(updateReqVO.getId());
        // 更新
        MaintanencePlanOperateDO updateObj = MaintanencePlanOperateConvert.INSTANCE.convert(updateReqVO);
        maintanencePlanOperateMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaintanencePlanOperate(Long id) {
        // 校验存在
        validateMaintanencePlanOperateExists(id);
        // 删除
        maintanencePlanOperateMapper.deleteById(id);
    }

    private void validateMaintanencePlanOperateExists(Long id) {
        if (maintanencePlanOperateMapper.selectById(id) == null) {
            throw exception(MAINTANENCE_PLAN_OPERATE_NOT_EXISTS);
        }
    }

    @Override
    public MaintanencePlanOperateDO getMaintanencePlanOperate(Long id) {
        return maintanencePlanOperateMapper.selectById(id);
    }

    @Override
    public List<MaintanencePlanOperateDO> getMaintanencePlanOperateList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return maintanencePlanOperateMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<MaintanencePlanOperateDO> getMaintanencePlanOperatePage(MaintanencePlanOperatePageReqVO pageReqVO) {
        return maintanencePlanOperateMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MaintanencePlanOperateDO> getMaintanencePlanOperateList(MaintanencePlanOperateExportReqVO exportReqVO) {
        return maintanencePlanOperateMapper.selectList(exportReqVO);
    }

}
