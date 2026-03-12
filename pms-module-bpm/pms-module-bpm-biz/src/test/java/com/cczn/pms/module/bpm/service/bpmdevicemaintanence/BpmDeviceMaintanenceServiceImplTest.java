package com.cczn.pms.module.bpm.service.bpmdevicemaintanence;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanence.BpmDeviceMaintanenceDO;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanence.vo.*;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanence.BpmDeviceMaintanenceMapper;
import com.cczn.pms.framework.common.pojo.PageResult;

import org.springframework.context.annotation.Import;
import java.util.*;

import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
import static com.cczn.pms.framework.test.core.util.AssertUtils.*;
import static com.cczn.pms.framework.test.core.util.RandomUtils.*;
import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.*;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link BpmDeviceMaintanenceServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmDeviceMaintanenceServiceImpl.class)
public class BpmDeviceMaintanenceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmDeviceMaintanenceServiceImpl deviceMaintanenceService;

    @Resource
    private BpmDeviceMaintanenceMapper bpmDeviceMaintanenceMapper;

    @Test
    public void testCreateDeviceMaintanence_success() {
        // 准备参数
        BpmDeviceMaintanenceCreateReqVO reqVO = randomPojo(BpmDeviceMaintanenceCreateReqVO.class);

        // 调用
        Long deviceMaintanenceId = deviceMaintanenceService.createDeviceMaintanence(1L, reqVO);
        // 断言
        assertNotNull(deviceMaintanenceId);
        // 校验记录的属性是否正确
        BpmDeviceMaintanenceDO deviceMaintanence = bpmDeviceMaintanenceMapper.selectById(deviceMaintanenceId);
        assertPojoEquals(reqVO, deviceMaintanence);
    }

    @Test
    public void testUpdateDeviceMaintanence_success() {
        // mock 数据
        BpmDeviceMaintanenceDO dbDeviceMaintanence = randomPojo(BpmDeviceMaintanenceDO.class);
        bpmDeviceMaintanenceMapper.insert(dbDeviceMaintanence);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmDeviceMaintanenceUpdateReqVO reqVO = randomPojo(BpmDeviceMaintanenceUpdateReqVO.class, o -> {
            o.setId(dbDeviceMaintanence.getId()); // 设置更新的 ID
        });

        // 调用
        deviceMaintanenceService.updateDeviceMaintanence(reqVO);
        // 校验是否更新正确
        BpmDeviceMaintanenceDO deviceMaintanence = bpmDeviceMaintanenceMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceMaintanence);
    }

    @Test
    public void testUpdateDeviceMaintanence_notExists() {
        // 准备参数
        BpmDeviceMaintanenceUpdateReqVO reqVO = randomPojo(BpmDeviceMaintanenceUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceMaintanenceService.updateDeviceMaintanence(reqVO), DEVICE_MAINTANENCE_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeviceMaintanence_success() {
        // mock 数据
        BpmDeviceMaintanenceDO dbDeviceMaintanence = randomPojo(BpmDeviceMaintanenceDO.class);
        bpmDeviceMaintanenceMapper.insert(dbDeviceMaintanence);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceMaintanence.getId();

        // 调用
        deviceMaintanenceService.deleteDeviceMaintanence(id,false);
       // 校验数据不存在了
       assertNull(bpmDeviceMaintanenceMapper.selectById(id));
    }

    @Test
    public void testDeleteDeviceMaintanence_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceMaintanenceService.deleteDeviceMaintanence(id,false), DEVICE_MAINTANENCE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceMaintanencePage() {
       // mock 数据
       BpmDeviceMaintanenceDO dbDeviceMaintanence = randomPojo(BpmDeviceMaintanenceDO.class, o -> { // 等会查询到
           o.setUserId(null);
           o.setType(null);
           o.setReason(null);
           o.setResult(null);
           o.setProcessInstanceId(null);
           o.setCreateTime(null);
       });
       bpmDeviceMaintanenceMapper.insert(dbDeviceMaintanence);
       // 测试 userId 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setUserId(null)));
       // 测试 type 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setType(null)));
       // 测试 reason 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setReason(null)));
       // 测试 result 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setResult(null)));
       // 测试 processInstanceId 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setProcessInstanceId(null)));
       // 测试 createTime 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceMaintanencePageReqVO reqVO = new BpmDeviceMaintanencePageReqVO();
       reqVO.setUserId(null);
       reqVO.setType(null);
       reqVO.setReason(null);
       reqVO.setResult(null);
       reqVO.setProcessInstanceId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<BpmDeviceMaintanenceRespVO> pageResult = deviceMaintanenceService.getDeviceMaintanencePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDeviceMaintanence, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceMaintanenceList() {
       // mock 数据
       BpmDeviceMaintanenceDO dbDeviceMaintanence = randomPojo(BpmDeviceMaintanenceDO.class, o -> { // 等会查询到
           o.setUserId(null);
           o.setType(null);
           o.setReason(null);
           o.setResult(null);
           o.setProcessInstanceId(null);
           o.setCreateTime(null);
       });
       bpmDeviceMaintanenceMapper.insert(dbDeviceMaintanence);
       // 测试 userId 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setUserId(null)));
       // 测试 type 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setType(null)));
       // 测试 reason 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setReason(null)));
       // 测试 result 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setResult(null)));
       // 测试 processInstanceId 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setProcessInstanceId(null)));
       // 测试 createTime 不匹配
       bpmDeviceMaintanenceMapper.insert(cloneIgnoreId(dbDeviceMaintanence, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceMaintanenceExportReqVO reqVO = new BpmDeviceMaintanenceExportReqVO();
       reqVO.setUserId(null);
       reqVO.setType(null);
       reqVO.setReason(null);
       reqVO.setResult(null);
       reqVO.setProcessInstanceId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<BpmDeviceMaintanenceDO> list = deviceMaintanenceService.getDeviceMaintanenceList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbDeviceMaintanence, list.get(0));
    }

}
