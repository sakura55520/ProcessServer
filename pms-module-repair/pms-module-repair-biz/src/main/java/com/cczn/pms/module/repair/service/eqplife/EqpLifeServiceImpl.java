package com.cczn.pms.module.repair.service.eqplife;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeCreateReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeExportReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifePageReqVO;
import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeUpdateReqVO;
import com.cczn.pms.module.repair.convert.eqplife.EqpLifeConvert;
import com.cczn.pms.module.repair.dal.dataobject.eqplife.EqpLifeDO;
import com.cczn.pms.module.repair.dal.mysql.eqplife.EqpLifeMapper;
import com.cczn.pms.module.system.dal.dataobject.eqp.EqpDO;
import com.cczn.pms.module.system.dal.dataobject.repair.RepairDO;
import com.cczn.pms.module.system.dal.mysql.eqp.EqpMapper;
import com.cczn.pms.module.system.dal.mysql.repair.RepairMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.cczn.pms.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.cczn.pms.module.repair.enums.ErrorCodeConstants.EQP_LIFE_NOT_EXISTS;


/**
 * 设备寿命管理 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class EqpLifeServiceImpl implements EqpLifeService {

    @Resource
    private EqpLifeMapper eqpLifeMapper;

    @Resource
    private EqpMapper eqpMapper;

    @Resource
    private RepairMapper repairMapper;

    @Override
    public Long createEqpLife(EqpLifeCreateReqVO createReqVO) {
        // 插入
        EqpLifeDO eqpLife = EqpLifeConvert.INSTANCE.convert(createReqVO);
        eqpLifeMapper.insert(eqpLife);
        // 返回
        return eqpLife.getId();
    }

    @Override
    public void updateEqpLife(EqpLifeUpdateReqVO updateReqVO) {
        // 校验存在
        validateEqpLifeExists(updateReqVO.getId());
        // 更新
        EqpLifeDO updateObj = EqpLifeConvert.INSTANCE.convert(updateReqVO);
        eqpLifeMapper.updateById(updateObj);
    }

    @Override
    public void deleteEqpLife(Long id) {
        // 校验存在
        validateEqpLifeExists(id);
        // 删除
        eqpLifeMapper.deleteById(id);
    }

    private void validateEqpLifeExists(Long id) {
        if (eqpLifeMapper.selectById(id) == null) {
            throw exception(EQP_LIFE_NOT_EXISTS);
        }
    }

    @Override
    public EqpLifeDO getEqpLife(Long id) {
        return eqpLifeMapper.selectById(id);
    }

    @Override
    public List<EqpLifeDO> getEqpLifeList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return eqpLifeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<EqpLifeDO> getEqpLifePage(EqpLifePageReqVO pageReqVO) {
        PageResult<EqpLifeDO> eqpLifeDOPageResult = eqpLifeMapper.selectPage(pageReqVO);
        for (EqpLifeDO eqpLifeDO : eqpLifeDOPageResult.getList()) {
            if ("设备".equals(pageReqVO.getType())){
                EqpDO eqpDO = eqpMapper.selectById(eqpLifeDO.getEqpRepairId());
                if (Objects.nonNull(eqpDO)){
                    eqpLifeDO.setEqpRepairModel(eqpDO.getEqpModel());
                    eqpLifeDO.setEqpRepairName(eqpDO.getEqpName());
                    eqpLifeDO.setEqpRepairNumber(eqpDO.getEqpNumber());
                }
            }else if ("备件".equals(pageReqVO.getType())){
                RepairDO repairDO = repairMapper.selectById(eqpLifeDO.getEqpRepairId());
                if (Objects.nonNull(repairDO)){
                    eqpLifeDO.setEqpRepairModel(repairDO.getRepairModel());
                    eqpLifeDO.setEqpRepairName(repairDO.getRepairName());
                    eqpLifeDO.setEqpRepairNumber(repairDO.getRepairNumber());
                }
            }

        }
        return eqpLifeDOPageResult;
    }

    @Override
    public List<EqpLifeDO> getEqpLifeList(EqpLifeExportReqVO exportReqVO) {
        return eqpLifeMapper.selectList(exportReqVO);
    }

}
