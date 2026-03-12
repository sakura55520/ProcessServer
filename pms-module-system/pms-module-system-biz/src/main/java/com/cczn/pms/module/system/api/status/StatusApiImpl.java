package com.cczn.pms.module.system.api.status;

import com.cczn.pms.module.system.service.SyncService;
import com.cczn.pms.module.system.service.status.EqpStatusModelService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class StatusApiImpl implements StatusApi{
    @Resource
    private EqpStatusModelService modelService;

    @Resource
    private SyncService syncService;

    @Override
    public void changeStatusByLogic(Long eqpId, String logic) {
        try {
            Boolean res = modelService.changeStatusByLogic(eqpId, logic);
            if (res){
                // api通知mes
                syncService.noticeMesApi(eqpId,logic);
            }
        }catch (Exception ignored){

        }
    }
}
