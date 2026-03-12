package com.cczn.pms.module.repair.api;

import com.cczn.pms.module.repair.controller.admin.eqplife.vo.EqpLifeExportReqVO;
import com.cczn.pms.module.repair.dal.dataobject.eqplife.EqpLifeDO;
import com.cczn.pms.module.repair.dal.mysql.eqplife.EqpLifeMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ModuleRepairApiImpl implements ModuleRepairApi{
    
    @Resource
    private EqpLifeMapper eqpLifeMapper;
    
    
    @Override
    public void updateLifeEqpName(Long eqpId, String newEqpName) {
        List<EqpLifeDO> list = eqpLifeMapper.selectList(new EqpLifeExportReqVO().setEqpRepairId(eqpId).setType("设备"));
        for (EqpLifeDO eqp : list) {
            eqp.setEqpRepairName(newEqpName);
        }
        eqpLifeMapper.updateBatch(list);
    }
}
