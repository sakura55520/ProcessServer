package com.cczn.pms.module.system.api.status;

public interface StatusApi {

    /**
     * 更改设备状态
     * @param eqpId
     * @param logic
     */
    void changeStatusByLogic(Long eqpId,String logic);
}
