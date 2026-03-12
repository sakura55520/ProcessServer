package com.cczn.pms.module.bpm.service.bpmdevicecheckmodulerelation;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicecheckmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicecheckmodulerelation.BpmDeviceCheckModuleRelationMapper;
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
 * {@link BpmDeviceCheckModuleRelationServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmDeviceCheckModuleRelationServiceImpl.class)
public class BpmDeviceCheckModuleRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmDeviceCheckModuleRelationServiceImpl deviceCheckModuleRelationService;

    @Resource
    private BpmDeviceCheckModuleRelationMapper bpmDeviceCheckModuleRelationMapper;

    @Test
    public void testCreateDeviceCheckModuleRelation_success() {
        // 准备参数
        BpmDeviceCheckModuleRelationCreateReqVO reqVO = randomPojo(BpmDeviceCheckModuleRelationCreateReqVO.class);

        // 调用
        Long deviceCheckModuleRelationId = deviceCheckModuleRelationService.createDeviceCheckModuleRelation(reqVO);
        // 断言
        assertNotNull(deviceCheckModuleRelationId);
        // 校验记录的属性是否正确
        BpmDeviceCheckModuleRelationDO deviceCheckModuleRelation = bpmDeviceCheckModuleRelationMapper.selectById(deviceCheckModuleRelationId);
        assertPojoEquals(reqVO, deviceCheckModuleRelation);
    }

    @Test
    public void testUpdateDeviceCheckModuleRelation_success() {
        // mock 数据
        BpmDeviceCheckModuleRelationDO dbDeviceCheckModuleRelation = randomPojo(BpmDeviceCheckModuleRelationDO.class);
        bpmDeviceCheckModuleRelationMapper.insert(dbDeviceCheckModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmDeviceCheckModuleRelationUpdateReqVO reqVO = randomPojo(BpmDeviceCheckModuleRelationUpdateReqVO.class, o -> {
            o.setId(dbDeviceCheckModuleRelation.getId()); // 设置更新的 ID
        });

        // 调用
        deviceCheckModuleRelationService.updateDeviceCheckModuleRelation(reqVO);
        // 校验是否更新正确
        BpmDeviceCheckModuleRelationDO deviceCheckModuleRelation = bpmDeviceCheckModuleRelationMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceCheckModuleRelation);
    }

    @Test
    public void testUpdateDeviceCheckModuleRelation_notExists() {
        // 准备参数
        BpmDeviceCheckModuleRelationUpdateReqVO reqVO = randomPojo(BpmDeviceCheckModuleRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceCheckModuleRelationService.updateDeviceCheckModuleRelation(reqVO), DEVICE_CHECK_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeviceCheckModuleRelation_success() {
        // mock 数据
        BpmDeviceCheckModuleRelationDO dbDeviceCheckModuleRelation = randomPojo(BpmDeviceCheckModuleRelationDO.class);
        bpmDeviceCheckModuleRelationMapper.insert(dbDeviceCheckModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceCheckModuleRelation.getId();

        // 调用
        deviceCheckModuleRelationService.deleteDeviceCheckModuleRelation(id);
       // 校验数据不存在了
       assertNull(bpmDeviceCheckModuleRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteDeviceCheckModuleRelation_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceCheckModuleRelationService.deleteDeviceCheckModuleRelation(id), DEVICE_CHECK_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceCheckModuleRelationPage() {
       // mock 数据
       BpmDeviceCheckModuleRelationDO dbDeviceCheckModuleRelation = randomPojo(BpmDeviceCheckModuleRelationDO.class, o -> { // 等会查询到
           o.setDeviceCheckId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       bpmDeviceCheckModuleRelationMapper.insert(dbDeviceCheckModuleRelation);
       // 测试 deviceCheckId 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setDeviceCheckId(null)));
       // 测试 eqpId 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceCheckModuleRelationPageReqVO reqVO = new BpmDeviceCheckModuleRelationPageReqVO();
       reqVO.setDeviceCheckId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<BpmDeviceCheckModuleRelationDO> pageResult = deviceCheckModuleRelationService.getDeviceCheckModuleRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDeviceCheckModuleRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceCheckModuleRelationList() {
       // mock 数据
       BpmDeviceCheckModuleRelationDO dbDeviceCheckModuleRelation = randomPojo(BpmDeviceCheckModuleRelationDO.class, o -> { // 等会查询到
           o.setDeviceCheckId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       bpmDeviceCheckModuleRelationMapper.insert(dbDeviceCheckModuleRelation);
       // 测试 deviceCheckId 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setDeviceCheckId(null)));
       // 测试 eqpId 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       bpmDeviceCheckModuleRelationMapper.insert(cloneIgnoreId(dbDeviceCheckModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceCheckModuleRelationExportReqVO reqVO = new BpmDeviceCheckModuleRelationExportReqVO();
       reqVO.setDeviceCheckId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<BpmDeviceCheckModuleRelationDO> list = deviceCheckModuleRelationService.getDeviceCheckModuleRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbDeviceCheckModuleRelation, list.get(0));
    }

}
