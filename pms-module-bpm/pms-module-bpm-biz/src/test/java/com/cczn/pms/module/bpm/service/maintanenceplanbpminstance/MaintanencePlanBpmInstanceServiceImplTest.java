package com.cczn.pms.module.bpm.service.maintanenceplanbpminstance;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.maintanenceplanbpminstance.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.maintanenceplanbpminstance.MaintanencePlanBpmInstanceDO;
import com.cczn.pms.module.bpm.dal.mysql.maintanenceplanbpminstance.MaintanencePlanBpmInstanceMapper;
import com.cczn.pms.framework.common.pojo.PageResult;

import javax.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.*;
import static com.cczn.pms.framework.test.core.util.AssertUtils.*;
import static com.cczn.pms.framework.test.core.util.RandomUtils.*;
import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.*;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.*;
import static com.cczn.pms.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link MaintanencePlanBpmInstanceServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(MaintanencePlanBpmInstanceServiceImpl.class)
public class MaintanencePlanBpmInstanceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private MaintanencePlanBpmInstanceServiceImpl maintanencePlanBpmInstanceService;

    @Resource
    private MaintanencePlanBpmInstanceMapper maintanencePlanBpmInstanceMapper;

    @Test
    public void testCreateMaintanencePlanBpmInstance_success() {
        // 准备参数
        MaintanencePlanBpmInstanceCreateReqVO reqVO = randomPojo(MaintanencePlanBpmInstanceCreateReqVO.class);

        // 调用
        Long maintanencePlanBpmInstanceId = maintanencePlanBpmInstanceService.createMaintanencePlanBpmInstance(reqVO);
        // 断言
        assertNotNull(maintanencePlanBpmInstanceId);
        // 校验记录的属性是否正确
        MaintanencePlanBpmInstanceDO maintanencePlanBpmInstance = maintanencePlanBpmInstanceMapper.selectById(maintanencePlanBpmInstanceId);
        assertPojoEquals(reqVO, maintanencePlanBpmInstance);
    }

    @Test
    public void testUpdateMaintanencePlanBpmInstance_success() {
        // mock 数据
        MaintanencePlanBpmInstanceDO dbMaintanencePlanBpmInstance = randomPojo(MaintanencePlanBpmInstanceDO.class);
        maintanencePlanBpmInstanceMapper.insert(dbMaintanencePlanBpmInstance);// @Sql: 先插入出一条存在的数据
        // 准备参数
        MaintanencePlanBpmInstanceUpdateReqVO reqVO = randomPojo(MaintanencePlanBpmInstanceUpdateReqVO.class, o -> {
            o.setId(dbMaintanencePlanBpmInstance.getId()); // 设置更新的 ID
        });

        // 调用
        maintanencePlanBpmInstanceService.updateMaintanencePlanBpmInstance(reqVO);
        // 校验是否更新正确
        MaintanencePlanBpmInstanceDO maintanencePlanBpmInstance = maintanencePlanBpmInstanceMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, maintanencePlanBpmInstance);
    }

    @Test
    public void testUpdateMaintanencePlanBpmInstance_notExists() {
        // 准备参数
        MaintanencePlanBpmInstanceUpdateReqVO reqVO = randomPojo(MaintanencePlanBpmInstanceUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> maintanencePlanBpmInstanceService.updateMaintanencePlanBpmInstance(reqVO), MAINTANENCE_PLAN_BPM_INSTANCE_NOT_EXISTS);
    }

    @Test
    public void testDeleteMaintanencePlanBpmInstance_success() {
        // mock 数据
        MaintanencePlanBpmInstanceDO dbMaintanencePlanBpmInstance = randomPojo(MaintanencePlanBpmInstanceDO.class);
        maintanencePlanBpmInstanceMapper.insert(dbMaintanencePlanBpmInstance);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbMaintanencePlanBpmInstance.getId();

        // 调用
        maintanencePlanBpmInstanceService.deleteMaintanencePlanBpmInstance(id);
       // 校验数据不存在了
       assertNull(maintanencePlanBpmInstanceMapper.selectById(id));
    }

    @Test
    public void testDeleteMaintanencePlanBpmInstance_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> maintanencePlanBpmInstanceService.deleteMaintanencePlanBpmInstance(id), MAINTANENCE_PLAN_BPM_INSTANCE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetMaintanencePlanBpmInstancePage() {
       // mock 数据
       MaintanencePlanBpmInstanceDO dbMaintanencePlanBpmInstance = randomPojo(MaintanencePlanBpmInstanceDO.class, o -> { // 等会查询到
           o.setBpmMaintanenceId(null);
           o.setBpmMaintanencePlanId(null);
           o.setProcessInstanceId(null);
           o.setCreateTime(null);
       });
       maintanencePlanBpmInstanceMapper.insert(dbMaintanencePlanBpmInstance);
       // 测试 bpmMaintanenceId 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setBpmMaintanenceId(null)));
       // 测试 bpmMaintanencePlanId 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setBpmMaintanencePlanId(null)));
       // 测试 processInstanceId 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setProcessInstanceId(null)));
       // 测试 createTime 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setCreateTime(null)));
       // 准备参数
       MaintanencePlanBpmInstancePageReqVO reqVO = new MaintanencePlanBpmInstancePageReqVO();
       reqVO.setBpmMaintanenceId(null);
       reqVO.setBpmMaintanencePlanId(null);
       reqVO.setProcessInstanceId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<MaintanencePlanBpmInstanceDO> pageResult = maintanencePlanBpmInstanceService.getMaintanencePlanBpmInstancePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbMaintanencePlanBpmInstance, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetMaintanencePlanBpmInstanceList() {
       // mock 数据
       MaintanencePlanBpmInstanceDO dbMaintanencePlanBpmInstance = randomPojo(MaintanencePlanBpmInstanceDO.class, o -> { // 等会查询到
           o.setBpmMaintanenceId(null);
           o.setBpmMaintanencePlanId(null);
           o.setProcessInstanceId(null);
           o.setCreateTime(null);
       });
       maintanencePlanBpmInstanceMapper.insert(dbMaintanencePlanBpmInstance);
       // 测试 bpmMaintanenceId 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setBpmMaintanenceId(null)));
       // 测试 bpmMaintanencePlanId 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setBpmMaintanencePlanId(null)));
       // 测试 processInstanceId 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setProcessInstanceId(null)));
       // 测试 createTime 不匹配
       maintanencePlanBpmInstanceMapper.insert(cloneIgnoreId(dbMaintanencePlanBpmInstance, o -> o.setCreateTime(null)));
       // 准备参数
       MaintanencePlanBpmInstanceExportReqVO reqVO = new MaintanencePlanBpmInstanceExportReqVO();
       reqVO.setBpmMaintanenceId(null);
       reqVO.setBpmMaintanencePlanId(null);
       reqVO.setProcessInstanceId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<MaintanencePlanBpmInstanceDO> list = maintanencePlanBpmInstanceService.getMaintanencePlanBpmInstanceList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbMaintanencePlanBpmInstance, list.get(0));
    }

}
