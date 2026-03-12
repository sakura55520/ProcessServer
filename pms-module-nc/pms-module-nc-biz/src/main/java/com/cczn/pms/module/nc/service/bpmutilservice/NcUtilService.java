package com.cczn.pms.module.nc.service.bpmutilservice;

import com.cczn.pms.framework.datapermission.core.annotation.DataPermission;

import java.util.Set;

/**
 * BPM 机器点检工作流 Service 接口
 *
 * @author 管理员
 */
public interface NcUtilService {


    /**
     * 获取nc仓仓库id
     * @return
     */
    @DataPermission(enable = false)
    Set<String> getWareHouseKeys();

    /**
     * 获取nc仓仓库id
     * @return
     */
    @DataPermission(enable = false)
    Set<String> getProdLineKeys();
}
