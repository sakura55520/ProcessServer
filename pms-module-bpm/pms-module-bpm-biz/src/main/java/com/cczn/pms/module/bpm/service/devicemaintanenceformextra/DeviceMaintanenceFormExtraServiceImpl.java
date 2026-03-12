package com.cczn.pms.module.bpm.service.devicemaintanenceformextra;

import com.cczn.pms.module.bpm.dal.mysql.devicemaintanenceformextra.DeviceMaintanenceFormExtraMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

/**
 * 保养明细导出 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class DeviceMaintanenceFormExtraServiceImpl implements DeviceMaintanenceFormExtraService {

    @Resource
    private DeviceMaintanenceFormExtraMapper deviceMaintanenceFormExtraMapper;


}
