package com.cczn.pms.module.bpm.service.bpmdevicerepairmodulerelation;

import com.cczn.pms.module.bpm.dal.dataobject.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationDO;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.bpmdevicerepairmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.mysql.bpmdevicerepairmodulerelation.BpmDeviceRepairModuleRelationMapper;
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
 * {@link BpmDeviceRepairModuleRelationServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmDeviceRepairModuleRelationServiceImpl.class)
public class BpmDeviceRepairModuleRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmDeviceRepairModuleRelationServiceImpl deviceRepairModuleRelationService;

    @Resource
    private BpmDeviceRepairModuleRelationMapper bpmDeviceRepairModuleRelationMapper;

    @Test
    public void testCreateDeviceRepairModuleRelation_success() {
        // 准备参数
        BpmDeviceRepairModuleRelationCreateReqVO reqVO = randomPojo(BpmDeviceRepairModuleRelationCreateReqVO.class);

        // 调用
        Long deviceRepairModuleRelationId = deviceRepairModuleRelationService.createDeviceRepairModuleRelation(reqVO);
        // 断言
        assertNotNull(deviceRepairModuleRelationId);
        // 校验记录的属性是否正确
        BpmDeviceRepairModuleRelationDO deviceRepairModuleRelation = bpmDeviceRepairModuleRelationMapper.selectById(deviceRepairModuleRelationId);
        assertPojoEquals(reqVO, deviceRepairModuleRelation);
    }

    @Test
    public void testUpdateDeviceRepairModuleRelation_success() {
        // mock 数据
        BpmDeviceRepairModuleRelationDO dbDeviceRepairModuleRelation = randomPojo(BpmDeviceRepairModuleRelationDO.class);
        bpmDeviceRepairModuleRelationMapper.insert(dbDeviceRepairModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmDeviceRepairModuleRelationUpdateReqVO reqVO = randomPojo(BpmDeviceRepairModuleRelationUpdateReqVO.class, o -> {
            o.setId(dbDeviceRepairModuleRelation.getId()); // 设置更新的 ID
        });

        // 调用
        deviceRepairModuleRelationService.updateDeviceRepairModuleRelation(reqVO);
        // 校验是否更新正确
        BpmDeviceRepairModuleRelationDO deviceRepairModuleRelation = bpmDeviceRepairModuleRelationMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, deviceRepairModuleRelation);
    }

    @Test
    public void testUpdateDeviceRepairModuleRelation_notExists() {
        // 准备参数
        BpmDeviceRepairModuleRelationUpdateReqVO reqVO = randomPojo(BpmDeviceRepairModuleRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deviceRepairModuleRelationService.updateDeviceRepairModuleRelation(reqVO), DEVICE_REPAIR_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeviceRepairModuleRelation_success() {
        // mock 数据
        BpmDeviceRepairModuleRelationDO dbDeviceRepairModuleRelation = randomPojo(BpmDeviceRepairModuleRelationDO.class);
        bpmDeviceRepairModuleRelationMapper.insert(dbDeviceRepairModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbDeviceRepairModuleRelation.getId();

        // 调用
        deviceRepairModuleRelationService.deleteDeviceRepairModuleRelation(id);
       // 校验数据不存在了
       assertNull(bpmDeviceRepairModuleRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteDeviceRepairModuleRelation_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> deviceRepairModuleRelationService.deleteDeviceRepairModuleRelation(id), DEVICE_REPAIR_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRepairModuleRelationPage() {
       // mock 数据
       BpmDeviceRepairModuleRelationDO dbDeviceRepairModuleRelation = randomPojo(BpmDeviceRepairModuleRelationDO.class, o -> { // 等会查询到
           o.setDeviceRepairId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       bpmDeviceRepairModuleRelationMapper.insert(dbDeviceRepairModuleRelation);
       // 测试 deviceRepairId 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setDeviceRepairId(null)));
       // 测试 eqpId 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceRepairModuleRelationPageReqVO reqVO = new BpmDeviceRepairModuleRelationPageReqVO();
       reqVO.setDeviceRepairId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<BpmDeviceRepairModuleRelationDO> pageResult = deviceRepairModuleRelationService.getDeviceRepairModuleRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDeviceRepairModuleRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeviceRepairModuleRelationList() {
       // mock 数据
       BpmDeviceRepairModuleRelationDO dbDeviceRepairModuleRelation = randomPojo(BpmDeviceRepairModuleRelationDO.class, o -> { // 等会查询到
           o.setDeviceRepairId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       bpmDeviceRepairModuleRelationMapper.insert(dbDeviceRepairModuleRelation);
       // 测试 deviceRepairId 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setDeviceRepairId(null)));
       // 测试 eqpId 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       bpmDeviceRepairModuleRelationMapper.insert(cloneIgnoreId(dbDeviceRepairModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmDeviceRepairModuleRelationExportReqVO reqVO = new BpmDeviceRepairModuleRelationExportReqVO();
       reqVO.setDeviceRepairId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<BpmDeviceRepairModuleRelationDO> list = deviceRepairModuleRelationService.getDeviceRepairModuleRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbDeviceRepairModuleRelation, list.get(0));
    }

}
