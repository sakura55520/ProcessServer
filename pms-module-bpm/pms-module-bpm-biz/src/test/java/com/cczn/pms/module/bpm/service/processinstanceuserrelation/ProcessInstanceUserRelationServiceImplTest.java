package com.cczn.pms.module.bpm.service.processinstanceuserrelation;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationCreateReqVO;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationExportReqVO;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationPageReqVO;
import com.cczn.pms.module.bpm.controller.admin.processinstanceuserrelation.vo.ProcessInstanceUserRelationUpdateReqVO;
import com.cczn.pms.module.bpm.dal.dataobject.processinstanceuserrelation.ProcessInstanceUserRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.processinstanceuserrelation.ProcessInstanceUserRelationMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.*;
import static com.cczn.pms.module.bpm.enums.ErrorCodeConstants.PROCESS_INSTANCE_USER_RELATION_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ProcessInstanceUserRelationServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(ProcessInstanceUserRelationServiceImpl.class)
public class ProcessInstanceUserRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ProcessInstanceUserRelationServiceImpl processInstanceUserRelationService;

    @Resource
    private ProcessInstanceUserRelationMapper processInstanceUserRelationMapper;

    @Test
    public void testCreateProcessInstanceUserRelation_success() {
        // 准备参数
        ProcessInstanceUserRelationCreateReqVO reqVO = randomPojo(ProcessInstanceUserRelationCreateReqVO.class);

        // 调用
        Long processInstanceUserRelationId =
                processInstanceUserRelationService.createProcessInstanceUserRelation(randomString(), 1L);
        // 断言
        assertNotNull(processInstanceUserRelationId);
        // 校验记录的属性是否正确
        ProcessInstanceUserRelationDO processInstanceUserRelation = processInstanceUserRelationMapper.selectById(processInstanceUserRelationId);
        assertPojoEquals(reqVO, processInstanceUserRelation);
    }

    @Test
    public void testUpdateProcessInstanceUserRelation_success() {
        // mock 数据
        ProcessInstanceUserRelationDO dbProcessInstanceUserRelation = randomPojo(ProcessInstanceUserRelationDO.class);
        processInstanceUserRelationMapper.insert(dbProcessInstanceUserRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ProcessInstanceUserRelationUpdateReqVO reqVO = randomPojo(ProcessInstanceUserRelationUpdateReqVO.class, o -> {
            o.setId(dbProcessInstanceUserRelation.getId()); // 设置更新的 ID
        });

        // 调用
        processInstanceUserRelationService.updateProcessInstanceUserRelation(reqVO);
        // 校验是否更新正确
        ProcessInstanceUserRelationDO processInstanceUserRelation = processInstanceUserRelationMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, processInstanceUserRelation);
    }

    @Test
    public void testUpdateProcessInstanceUserRelation_notExists() {
        // 准备参数
        ProcessInstanceUserRelationUpdateReqVO reqVO = randomPojo(ProcessInstanceUserRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> processInstanceUserRelationService.updateProcessInstanceUserRelation(reqVO), PROCESS_INSTANCE_USER_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteProcessInstanceUserRelation_success() {
        // mock 数据
        ProcessInstanceUserRelationDO dbProcessInstanceUserRelation = randomPojo(ProcessInstanceUserRelationDO.class);
        processInstanceUserRelationMapper.insert(dbProcessInstanceUserRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbProcessInstanceUserRelation.getId();

        // 调用
        processInstanceUserRelationService.deleteProcessInstanceUserRelation(id);
        // 校验数据不存在了
        assertNull(processInstanceUserRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteProcessInstanceUserRelation_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> processInstanceUserRelationService.deleteProcessInstanceUserRelation(id), PROCESS_INSTANCE_USER_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessInstanceUserRelationPage() {
        // mock 数据
        ProcessInstanceUserRelationDO dbProcessInstanceUserRelation = randomPojo(ProcessInstanceUserRelationDO.class, o -> { // 等会查询到
            o.setProcessInstanceId(null);
            o.setUserId(null);
            o.setCreateTime(null);
        });
        processInstanceUserRelationMapper.insert(dbProcessInstanceUserRelation);
        // 测试 processInstanceId 不匹配
        processInstanceUserRelationMapper.insert(cloneIgnoreId(dbProcessInstanceUserRelation, o -> o.setProcessInstanceId(null)));
        // 测试 userId 不匹配
        processInstanceUserRelationMapper.insert(cloneIgnoreId(dbProcessInstanceUserRelation, o -> o.setUserId(null)));
        // 测试 createTime 不匹配
        processInstanceUserRelationMapper.insert(cloneIgnoreId(dbProcessInstanceUserRelation, o -> o.setCreateTime(null)));
        // 准备参数
        ProcessInstanceUserRelationPageReqVO reqVO = new ProcessInstanceUserRelationPageReqVO();
        reqVO.setProcessInstanceId(null);
        reqVO.setUserId(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<ProcessInstanceUserRelationDO> pageResult = processInstanceUserRelationService.getProcessInstanceUserRelationPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbProcessInstanceUserRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessInstanceUserRelationList() {
        // mock 数据
        ProcessInstanceUserRelationDO dbProcessInstanceUserRelation = randomPojo(ProcessInstanceUserRelationDO.class, o -> { // 等会查询到
            o.setProcessInstanceId(null);
            o.setUserId(null);
            o.setCreateTime(null);
        });
        processInstanceUserRelationMapper.insert(dbProcessInstanceUserRelation);
        // 测试 processInstanceId 不匹配
        processInstanceUserRelationMapper.insert(cloneIgnoreId(dbProcessInstanceUserRelation, o -> o.setProcessInstanceId(null)));
        // 测试 userId 不匹配
        processInstanceUserRelationMapper.insert(cloneIgnoreId(dbProcessInstanceUserRelation, o -> o.setUserId(null)));
        // 测试 createTime 不匹配
        processInstanceUserRelationMapper.insert(cloneIgnoreId(dbProcessInstanceUserRelation, o -> o.setCreateTime(null)));
        // 准备参数
        ProcessInstanceUserRelationExportReqVO reqVO = new ProcessInstanceUserRelationExportReqVO();
        reqVO.setProcessInstanceId(null);
        reqVO.setUserId(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        List<ProcessInstanceUserRelationDO> list = processInstanceUserRelationService.getProcessInstanceUserRelationList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbProcessInstanceUserRelation, list.get(0));
    }

}
