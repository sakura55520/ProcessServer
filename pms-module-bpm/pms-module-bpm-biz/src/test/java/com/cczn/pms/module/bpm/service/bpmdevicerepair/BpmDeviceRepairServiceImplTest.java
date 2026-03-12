package com.cczn.pms.module.bpm.service.bpmdevicerepair;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.mqtt.rabbitmq.core.MqttRabbitmqClient;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepair.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepair.BpmDeviceRepairDO;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepair.BpmDeviceRepairMapper;
import com.google.gson.Gson;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.DEVICE_REPAIR_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link BpmDeviceRepairServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmDeviceRepairServiceImpl.class)
public class BpmDeviceRepairServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmDeviceRepairServiceImpl deviceRepairService;

    @Resource
    private BpmDeviceRepairMapper deviceRepairMapper;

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


    @Test
    public void testCreateDeviceRepair_success() {
        // 准备参数
        BpmDeviceRepairCreateReqVO reqVO = randomPojo(BpmDeviceRepairCreateReqVO.class);

        // 调用
        Long deviceRepairId = deviceRepairService.createDeviceRepair(1L, reqVO);
        // 断言
        assertNotNull(deviceRepairId);
        // 校验记录的属性是否正确
        BpmDeviceRepairDO deviceRepair = deviceRepairMapper.selectById(deviceRepairId);
        assertPojoEquals(reqVO, deviceRepair);
    }

    @Test
    public void testUpdateDeviceRepair_success() {
        // mock 数据
        BpmDeviceRepairDO dbDeviceRepair = randomPojo(BpmDeviceRepairDO.class);
        deviceRepairMapper.insert(dbDeviceRepair);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmDeviceRepairUpdateReqVO reqVO = randomPojo(BpmDeviceRepairUpdateReqVO.class, o -> {
            o.setId(dbDeviceRepair.getId()); // 设置更新的 ID
        });

        // 调用
        deviceRepairService.updateDeviceRepair(reqVO);
        // 校验是否更新正确
        BpmDeviceRepairDO deviceRepair = deviceRepairMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceRepair);
    }

    @Test
    public void testUpdateDeviceRepair_notExists() {
        // 准备参数
        BpmDeviceRepairUpdateReqVO reqVO = randomPojo(BpmDeviceRepairUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceRepairService.updateDeviceRepair(reqVO), DEVICE_REPAIR_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeviceRepair_success() {
        // mock 数据
        BpmDeviceRepairDO dbDeviceRepair = randomPojo(BpmDeviceRepairDO.class);
        deviceRepairMapper.insert(dbDeviceRepair);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceRepair.getId();

        // 调用
        deviceRepairService.deleteDeviceRepair(id,false);
        // 校验数据不存在了
        assertNull(deviceRepairMapper.selectById(id));
    }

    @Test
    public void testDeleteDeviceRepair_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceRepairService.deleteDeviceRepair(id,false), DEVICE_REPAIR_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRepairPage() {
        // mock 数据
        BpmDeviceRepairDO dbDeviceRepair = randomPojo(BpmDeviceRepairDO.class, o -> { // 等会查询到
            o.setProcessInstanceId(null);
            o.setCreateTime(null);
            o.setUserId(null);
            o.setType(null);
            o.setReason(null);
            o.setResult(null);
        });
        deviceRepairMapper.insert(dbDeviceRepair);
        // 测试 processInstanceId 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setProcessInstanceId(null)));
        // 测试 createTime 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setCreateTime(null)));
        // 测试 userId 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setUserId(null)));
        // 测试 type 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setType(null)));
        // 测试 reason 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setReason(null)));
        // 测试 result 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setResult(null)));
        // 准备参数
        BpmDeviceRepairPageReqVO reqVO = new BpmDeviceRepairPageReqVO();
        reqVO.setProcessInstanceId(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setUserId(null);
        reqVO.setType(null);
        reqVO.setReason(null);
        reqVO.setResult(null);

        // 调用
        PageResult<BpmDeviceRepairRespVO> pageResult = deviceRepairService.getDeviceRepairPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbDeviceRepair, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRepairList() {
        // mock 数据
        BpmDeviceRepairDO dbDeviceRepair = randomPojo(BpmDeviceRepairDO.class, o -> { // 等会查询到
            o.setProcessInstanceId(null);
            o.setCreateTime(null);
            o.setUserId(null);
            o.setType(null);
            o.setReason(null);
            o.setResult(null);
        });
        deviceRepairMapper.insert(dbDeviceRepair);
        // 测试 processInstanceId 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setProcessInstanceId(null)));
        // 测试 createTime 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setCreateTime(null)));
        // 测试 userId 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setUserId(null)));
        // 测试 type 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setType(null)));
        // 测试 reason 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setReason(null)));
        // 测试 result 不匹配
        deviceRepairMapper.insert(cloneIgnoreId(dbDeviceRepair, o -> o.setResult(null)));
        // 准备参数
        BpmDeviceRepairExportReqVO reqVO = new BpmDeviceRepairExportReqVO();
        reqVO.setProcessInstanceId(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setUserId(null);
        reqVO.setType(null);
        reqVO.setReason(null);
        reqVO.setResult(null);

        // 调用
        List<BpmDeviceRepairDO> list = deviceRepairService.getDeviceRepairList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbDeviceRepair, list.get(0));
    }

}
