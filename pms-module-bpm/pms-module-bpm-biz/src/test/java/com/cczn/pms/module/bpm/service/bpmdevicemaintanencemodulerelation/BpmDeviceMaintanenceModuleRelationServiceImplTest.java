package com.cczn.pms.module.bpm.service.bpmdevicemaintanencemodulerelation;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationDO;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicemaintanencemodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicemaintanencemodulerelation.BpmDeviceMaintanenceModuleRelationMapper;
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
 * {@link BpmDeviceMaintanenceModuleRelationServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmDeviceMaintanenceModuleRelationServiceImpl.class)
public class BpmDeviceMaintanenceModuleRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmDeviceMaintanenceModuleRelationServiceImpl deviceMaintanenceModuleRelationService;

    @Resource
    private BpmDeviceMaintanenceModuleRelationMapper bpmDeviceMaintanenceModuleRelationMapper;

    @Test
    public void testCreateDeviceMaintanenceModuleRelation_success() {
        // 准备参数
        BpmDeviceMaintanenceModuleRelationCreateReqVO reqVO = randomPojo(BpmDeviceMaintanenceModuleRelationCreateReqVO.class);

        // 调用
        Long deviceMaintanenceModuleRelationId = deviceMaintanenceModuleRelationService.createDeviceMaintanenceModuleRelation(reqVO);
        // 断言
        assertNotNull(deviceMaintanenceModuleRelationId);
        // 校验记录的属性是否正确
        BpmDeviceMaintanenceModuleRelationDO deviceMaintanenceModuleRelation = bpmDeviceMaintanenceModuleRelationMapper.selectById(deviceMaintanenceModuleRelationId);
        assertPojoEquals(reqVO, deviceMaintanenceModuleRelation);
    }

    @Test
    public void testUpdateDeviceMaintanenceModuleRelation_success() {
        // mock 数据
        BpmDeviceMaintanenceModuleRelationDO dbDeviceMaintanenceModuleRelation = randomPojo(BpmDeviceMaintanenceModuleRelationDO.class);
        bpmDeviceMaintanenceModuleRelationMapper.insert(dbDeviceMaintanenceModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmDeviceMaintanenceModuleRelationUpdateReqVO reqVO = randomPojo(BpmDeviceMaintanenceModuleRelationUpdateReqVO.class, o -> {
            o.setId(dbDeviceMaintanenceModuleRelation.getId()); // 设置更新的 ID
        });

        // 调用
        deviceMaintanenceModuleRelationService.updateDeviceMaintanenceModuleRelation(reqVO);
        // 校验是否更新正确
        BpmDeviceMaintanenceModuleRelationDO deviceMaintanenceModuleRelation = bpmDeviceMaintanenceModuleRelationMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceMaintanenceModuleRelation);
    }

    @Test
    public void testUpdateDeviceMaintanenceModuleRelation_notExists() {
        // 准备参数
        BpmDeviceMaintanenceModuleRelationUpdateReqVO reqVO = randomPojo(BpmDeviceMaintanenceModuleRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceMaintanenceModuleRelationService.updateDeviceMaintanenceModuleRelation(reqVO), DEVICE_MAINTANENCE_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeviceMaintanenceModuleRelation_success() {
        // mock 数据
        BpmDeviceMaintanenceModuleRelationDO dbDeviceMaintanenceModuleRelation = randomPojo(BpmDeviceMaintanenceModuleRelationDO.class);
        bpmDeviceMaintanenceModuleRelationMapper.insert(dbDeviceMaintanenceModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceMaintanenceModuleRelation.getId();

        // 调用
        deviceMaintanenceModuleRelationService.deleteDeviceMaintanenceModuleRelation(id);
       // 校验数据不存在了
       assertNull(bpmDeviceMaintanenceModuleRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteDeviceMaintanenceModuleRelation_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceMaintanenceModuleRelationService.deleteDeviceMaintanenceModuleRelation(id), DEVICE_MAINTANENCE_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceMaintanenceModuleRelationPage() {
       // mock 数据
       BpmDeviceMaintanenceModuleRelationDO dbDeviceMaintanenceModuleRelation = randomPojo(BpmDeviceMaintanenceModuleRelationDO.class, o -> { // 等会查询到
           o.setDeviceMaintanenceId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       bpmDeviceMaintanenceModuleRelationMapper.insert(dbDeviceMaintanenceModuleRelation);
       // 测试 deviceMaintanenceId 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setDeviceMaintanenceId(null)));
       // 测试 eqpId 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceMaintanenceModuleRelationPageReqVO reqVO = new BpmDeviceMaintanenceModuleRelationPageReqVO();
       reqVO.setDeviceMaintanenceId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<BpmDeviceMaintanenceModuleRelationDO> pageResult = deviceMaintanenceModuleRelationService.getDeviceMaintanenceModuleRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDeviceMaintanenceModuleRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceMaintanenceModuleRelationList() {
       // mock 数据
       BpmDeviceMaintanenceModuleRelationDO dbDeviceMaintanenceModuleRelation = randomPojo(BpmDeviceMaintanenceModuleRelationDO.class, o -> { // 等会查询到
           o.setDeviceMaintanenceId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       bpmDeviceMaintanenceModuleRelationMapper.insert(dbDeviceMaintanenceModuleRelation);
       // 测试 deviceMaintanenceId 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setDeviceMaintanenceId(null)));
       // 测试 eqpId 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       bpmDeviceMaintanenceModuleRelationMapper.insert(cloneIgnoreId(dbDeviceMaintanenceModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceMaintanenceModuleRelationExportReqVO reqVO = new BpmDeviceMaintanenceModuleRelationExportReqVO();
       reqVO.setDeviceMaintanenceId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<BpmDeviceMaintanenceModuleRelationDO> list = deviceMaintanenceModuleRelationService.getDeviceMaintanenceModuleRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbDeviceMaintanenceModuleRelation, list.get(0));
    }

}
