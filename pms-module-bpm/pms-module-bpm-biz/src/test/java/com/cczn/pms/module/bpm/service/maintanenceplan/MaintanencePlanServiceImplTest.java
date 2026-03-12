package com.cczn.pms.module.bpm.service.maintanenceplan;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.bpm.controller.admin.maintanenceplan.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanDO;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplan.MaintanencePlanEqpDO;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplan.MaintanencePlanMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.MAINTANENCE_PLAN_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link MaintanencePlanServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(MaintanencePlanServiceImpl.class)
public class MaintanencePlanServiceImplTest extends BaseDbUnitTest {

    @Resource
    private MaintanencePlanServiceImpl maintanencePlanService;

    @Resource
    private MaintanencePlanMapper maintanencePlanMapper;

    @Test
    public void testCreateMaintanencePlan_success() {
        // 准备参数
        MaintanencePlanCreateReqVO reqVO = randomPojo(MaintanencePlanCreateReqVO.class);

        // 调用
        Long maintanencePlanId = maintanencePlanService.createMaintanencePlan(getLoginUserId(), reqVO);
        // 断言
        assertNotNull(maintanencePlanId);
        // 校验记录的属性是否正确
        MaintanencePlanDO maintanencePlan = maintanencePlanMapper.selectById(maintanencePlanId);
        assertPojoEquals(reqVO, maintanencePlan);
    }

    @Test
    public void testUpdateMaintanencePlan_success() {
        // mock 数据
        MaintanencePlanDO dbMaintanencePlan = randomPojo(MaintanencePlanDO.class);
        maintanencePlanMapper.insert(dbMaintanencePlan);// @Sql: 先插入出一条存在的数据
        // 准备参数
        MaintanencePlanUpdateReqVO reqVO = randomPojo(MaintanencePlanUpdateReqVO.class, o -> {
            o.setId(dbMaintanencePlan.getId()); // 设置更新的 ID
        });

        // 调用
        maintanencePlanService.updateMaintanencePlan(reqVO);
        // 校验是否更新正确
        MaintanencePlanDO maintanencePlan = maintanencePlanMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, maintanencePlan);
    }

    @Test
    public void testUpdateMaintanencePlan_notExists() {
        // 准备参数
        MaintanencePlanUpdateReqVO reqVO = randomPojo(MaintanencePlanUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> maintanencePlanService.updateMaintanencePlan(reqVO), MAINTANENCE_PLAN_NOT_EXISTS);
    }

    @Test
    public void testDeleteMaintanencePlan_success() {
        // mock 数据
        MaintanencePlanDO dbMaintanencePlan = randomPojo(MaintanencePlanDO.class);
        maintanencePlanMapper.insert(dbMaintanencePlan);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbMaintanencePlan.getId();

        // 调用
        maintanencePlanService.deleteMaintanencePlan(id);
        // 校验数据不存在了
        assertNull(maintanencePlanMapper.selectById(id));
    }

    @Test
    public void testDeleteMaintanencePlan_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> maintanencePlanService.deleteMaintanencePlan(id), MAINTANENCE_PLAN_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetMaintanencePlanPage() {
        // mock 数据
        MaintanencePlanDO dbMaintanencePlan = randomPojo(MaintanencePlanDO.class, o -> { // 等会查询到
            o.setUserId(null);
            o.setType(null);
            o.setBelong(null);
            o.setActualCompleteTime(null);
            o.setComment(null);
            o.setCreateTime(null);
            o.setEqpId(null);
            o.setEqpName(null);
            o.setPlanTime(null);
            o.setScheduleTime(null);
            o.setStatus(null);
        });
        maintanencePlanMapper.insert(dbMaintanencePlan);
        // 测试 userId 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setUserId(null)));
        // 测试 type 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setType(null)));
        // 测试 belong 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setBelong(null)));
        // 测试 actualCompleteTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setActualCompleteTime(null)));
        // 测试 comment 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setComment(null)));
        // 测试 createTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setCreateTime(null)));
        // 测试 eqpId 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setEqpId(null)));
        // 测试 eqpName 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setEqpName(null)));
        // 测试 planTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setPlanTime(null)));
        // 测试 scheduleTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setScheduleTime(null)));
        // 测试 status 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setStatus(null)));
        // 准备参数
        MaintanencePlanPageReqVO reqVO = new MaintanencePlanPageReqVO();
        reqVO.setUserId(null);
        reqVO.setType(null);
        reqVO.setBelong(null);
        reqVO.setActualCompleteTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setComment(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setEqpId(null);
        reqVO.setEqpName(null);
        reqVO.setPlanTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setScheduleTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setStatus(null);

        // 调用
        PageResult<MaintanencePlanEqpDO> pageResult = maintanencePlanService.getMaintanencePlanPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbMaintanencePlan, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetMaintanencePlanList() {
        // mock 数据
        MaintanencePlanDO dbMaintanencePlan = randomPojo(MaintanencePlanDO.class, o -> { // 等会查询到
            o.setUserId(null);
            o.setType(null);
            o.setBelong(null);
            o.setActualCompleteTime(null);
            o.setComment(null);
            o.setCreateTime(null);
            o.setEqpId(null);
            o.setEqpName(null);
            o.setPlanTime(null);
            o.setScheduleTime(null);
            o.setStatus(null);
        });
        maintanencePlanMapper.insert(dbMaintanencePlan);
        // 测试 userId 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setUserId(null)));
        // 测试 type 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setType(null)));
        // 测试 belong 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setBelong(null)));
        // 测试 actualCompleteTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setActualCompleteTime(null)));
        // 测试 comment 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setComment(null)));
        // 测试 createTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setCreateTime(null)));
        // 测试 eqpId 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setEqpId(null)));
        // 测试 eqpName 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setEqpName(null)));
        // 测试 planTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setPlanTime(null)));
        // 测试 scheduleTime 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setScheduleTime(null)));
        // 测试 status 不匹配
        maintanencePlanMapper.insert(cloneIgnoreId(dbMaintanencePlan, o -> o.setStatus(null)));
        // 准备参数
        MaintanencePlanExportReqVO reqVO = new MaintanencePlanExportReqVO();
        reqVO.setUserId(null);
        reqVO.setType(null);
        reqVO.setBelong(null);
        reqVO.setActualCompleteTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setComment(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setEqpId(null);
        reqVO.setEqpName(null);
        reqVO.setPlanTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setScheduleTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setStatus(null);

        // 调用
        List<MaintanencePlanExcelVO> list = maintanencePlanService.getMaintanencePlanList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbMaintanencePlan, list.get(0));
    }

}
