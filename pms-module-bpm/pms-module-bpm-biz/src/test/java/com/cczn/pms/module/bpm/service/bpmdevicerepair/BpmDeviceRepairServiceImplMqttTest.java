package com.cczn.pms.module.bpm.service.bpmdevicerepair;

import com.cczn.pms.framework.mqtt.rabbitmq.core.MqttRabbitmqClient;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;

/**
 * {@link BpmDeviceRepairServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmDeviceRepairServiceImpl.class)
public class BpmDeviceRepairServiceImplMqttTest extends BaseDbUnitTest {

    @Resource
    private MqttRabbitmqClient mqttRabbitmqClient;

    @Test
    public void mqtt() {
        List<BpmDeviceRepairModuleRelationDO> l = new ArrayList<>();
        l.add(new BpmDeviceRepairModuleRelationDO().setEqpName("A01"));
        Map<String, Object> map = new HashMap<>();
        map.put("taskType", "设备维修");
        map.put("taskTypeDetail", "设备维修");
        map.put("userId", 1L);
        map.put("eqps", l);
        map.put("taskStatus", 0L); //0 待接单 1 已接单 10 已完成

        mqttRabbitmqClient.publishMessage("pms-task", new Gson().toJson(map), 2);
    }


}
