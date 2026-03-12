package com.cczn.pms.module.bpm.service.devicerepairformextra;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.bpm.dal.mysql.devicerepairformextra.DeviceRepairFormExtraMapper;
import org.springframework.context.annotation.Import;

import javax.annotation.Resource;

/**
 * {@link DeviceRepairFormExtraServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(DeviceRepairFormExtraServiceImpl.class)
public class DeviceRepairFormExtraServiceImplTest extends BaseDbUnitTest {

    @Resource
    private DeviceRepairFormExtraServiceImpl deviceRepairFormExtraService;

    @Resource
    private DeviceRepairFormExtraMapper deviceRepairFormExtraMapper;

}
