package com.cczn.pms.module.bpm.service.bpmdevicecheck;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheck.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheck.BpmDeviceCheckDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheck.BpmDeviceCheckMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.DEVICE_CHECK_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link BpmDeviceCheckServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmDeviceCheckServiceImpl.class)
public class BpmDeviceCheckServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmDeviceCheckServiceImpl deviceCheckService;

    @Resource
    private BpmDeviceCheckMapper bpmDeviceCheckMapper;

    @Test
    public void testCreateDeviceCheck_success() {
        // 准备参数
        BpmDeviceCheckCreateReqVO reqVO = randomPojo(BpmDeviceCheckCreateReqVO.class);

        // 调用
        Long deviceCheckId = deviceCheckService.createDeviceCheck(1L, reqVO);
        // 断言
        assertNotNull(deviceCheckId);
        // 校验记录的属性是否正确
        BpmDeviceCheckDO deviceCheck = bpmDeviceCheckMapper.selectById(deviceCheckId);
        assertPojoEquals(reqVO, deviceCheck);
    }

    @Test
    public void testUpdateDeviceCheck_success() {
        // mock 数据
        BpmDeviceCheckDO dbDeviceCheck = randomPojo(BpmDeviceCheckDO.class);
        bpmDeviceCheckMapper.insert(dbDeviceCheck);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmDeviceCheckUpdateReqVO reqVO = randomPojo(BpmDeviceCheckUpdateReqVO.class, o -> {
            o.setId(dbDeviceCheck.getId()); // 设置更新的 ID
        });

        // 调用
        deviceCheckService.updateDeviceCheck(reqVO);
        // 校验是否更新正确
        BpmDeviceCheckDO deviceCheck = bpmDeviceCheckMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceCheck);
    }

    @Test
    public void testUpdateDeviceCheck_notExists() {
        // 准备参数
        BpmDeviceCheckUpdateReqVO reqVO = randomPojo(BpmDeviceCheckUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceCheckService.updateDeviceCheck(reqVO), DEVICE_CHECK_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeviceCheck_success() {
        // mock 数据
        BpmDeviceCheckDO dbDeviceCheck = randomPojo(BpmDeviceCheckDO.class);
        bpmDeviceCheckMapper.insert(dbDeviceCheck);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceCheck.getId();

        // 调用
        deviceCheckService.deleteDeviceCheck(id,false);
        // 校验数据不存在了
        assertNull(bpmDeviceCheckMapper.selectById(id));
    }

    @Test
    public void testDeleteDeviceCheck_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceCheckService.deleteDeviceCheck(id,false), DEVICE_CHECK_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceCheckPage() {
        // mock 数据
        BpmDeviceCheckDO dbDeviceCheck = randomPojo(BpmDeviceCheckDO.class, o -> { // 等会查询到
            o.setUserId(null);
            o.setType(null);
            o.setReason(null);
            o.setResult(null);
            o.setProcessInstanceId(null);
            o.setCreateTime(null);
        });
        bpmDeviceCheckMapper.insert(dbDeviceCheck);
        // 测试 userId 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setUserId(null)));
        // 测试 type 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setType(null)));
        // 测试 reason 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setReason(null)));
        // 测试 result 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setResult(null)));
        // 测试 processInstanceId 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setProcessInstanceId(null)));
        // 测试 createTime 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setCreateTime(null)));
        // 准备参数
        BpmDeviceCheckPageReqVO reqVO = new BpmDeviceCheckPageReqVO();
        reqVO.setUserId(null);
        reqVO.setType(null);
        reqVO.setReason(null);
        reqVO.setResult(null);
        reqVO.setProcessInstanceId(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<BpmDeviceCheckRespVO> pageResult = deviceCheckService.getDeviceCheckPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbDeviceCheck, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceCheckList() {
        // mock 数据
        BpmDeviceCheckDO dbDeviceCheck = randomPojo(BpmDeviceCheckDO.class, o -> { // 等会查询到
            o.setUserId(null);
            o.setType(null);
            o.setReason(null);
            o.setResult(null);
            o.setProcessInstanceId(null);
            o.setCreateTime(null);
        });
        bpmDeviceCheckMapper.insert(dbDeviceCheck);
        // 测试 userId 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setUserId(null)));
        // 测试 type 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setType(null)));
        // 测试 reason 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setReason(null)));
        // 测试 result 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setResult(null)));
        // 测试 processInstanceId 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setProcessInstanceId(null)));
        // 测试 createTime 不匹配
        bpmDeviceCheckMapper.insert(cloneIgnoreId(dbDeviceCheck, o -> o.setCreateTime(null)));
        // 准备参数
        BpmDeviceCheckExportReqVO reqVO = new BpmDeviceCheckExportReqVO();
        reqVO.setUserId(null);
        reqVO.setType(null);
        reqVO.setReason(null);
        reqVO.setResult(null);
        reqVO.setProcessInstanceId(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        List<BpmDeviceCheckDO> list = deviceCheckService.getDeviceCheckList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbDeviceCheck, list.get(0));
    }

}
