package com.cczn.pms.module.bpm.service.bpmprocessdefinitionmodulerelation;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.bpm.controller.admin.bpmprocessdefinitionmodulerelation.vo.*;
import com.cczn.pms.module.bpm.dal.dataobject.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationDO;
import com.cczn.pms.module.bpm.dal.mysql.bpmprocessdefinitionmodulerelation.BpmProcessDefinitionModuleRelationMapper;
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
 * {@link BpmProcessDefinitionModuleRelationServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(BpmProcessDefinitionModuleRelationServiceImpl.class)
public class BpmProcessDefinitionModuleRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BpmProcessDefinitionModuleRelationServiceImpl processDefinitionModuleRelationService;

    @Resource
    private BpmProcessDefinitionModuleRelationMapper processDefinitionModuleRelationMapper;

    @Test
    public void testCreateProcessDefinitionModuleRelation_success() {
        // 准备参数
        BpmProcessDefinitionModuleRelationCreateReqVO reqVO = randomPojo(BpmProcessDefinitionModuleRelationCreateReqVO.class);

        // 调用
        Long processDefinitionModuleRelationId = processDefinitionModuleRelationService.createProcessDefinitionModuleRelation(reqVO);
        // 断言
        assertNotNull(processDefinitionModuleRelationId);
        // 校验记录的属性是否正确
        BpmProcessDefinitionModuleRelationDO processDefinitionModuleRelation = processDefinitionModuleRelationMapper.selectById(processDefinitionModuleRelationId);
        assertPojoEquals(reqVO, processDefinitionModuleRelation);
    }

    @Test
    public void testUpdateProcessDefinitionModuleRelation_success() {
        // mock 数据
        BpmProcessDefinitionModuleRelationDO dbProcessDefinitionModuleRelation = randomPojo(BpmProcessDefinitionModuleRelationDO.class);
        processDefinitionModuleRelationMapper.insert(dbProcessDefinitionModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BpmProcessDefinitionModuleRelationUpdateReqVO reqVO = randomPojo(BpmProcessDefinitionModuleRelationUpdateReqVO.class, o -> {
            o.setId(dbProcessDefinitionModuleRelation.getId()); // 设置更新的 ID
        });

        // 调用
        processDefinitionModuleRelationService.updateProcessDefinitionModuleRelation(reqVO);
        // 校验是否更新正确
        BpmProcessDefinitionModuleRelationDO processDefinitionModuleRelation = processDefinitionModuleRelationMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, processDefinitionModuleRelation);
    }

    @Test
    public void testUpdateProcessDefinitionModuleRelation_notExists() {
        // 准备参数
        BpmProcessDefinitionModuleRelationUpdateReqVO reqVO = randomPojo(BpmProcessDefinitionModuleRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> processDefinitionModuleRelationService.updateProcessDefinitionModuleRelation(reqVO), PROCESS_DEFINITION_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteProcessDefinitionModuleRelation_success() {
        // mock 数据
        BpmProcessDefinitionModuleRelationDO dbProcessDefinitionModuleRelation = randomPojo(BpmProcessDefinitionModuleRelationDO.class);
        processDefinitionModuleRelationMapper.insert(dbProcessDefinitionModuleRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbProcessDefinitionModuleRelation.getId();

        // 调用
        processDefinitionModuleRelationService.deleteProcessDefinitionModuleRelation(id);
       // 校验数据不存在了
       assertNull(processDefinitionModuleRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteProcessDefinitionModuleRelation_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> processDefinitionModuleRelationService.deleteProcessDefinitionModuleRelation(id), PROCESS_DEFINITION_MODULE_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessDefinitionModuleRelationPage() {
       // mock 数据
       BpmProcessDefinitionModuleRelationDO dbProcessDefinitionModuleRelation = randomPojo(BpmProcessDefinitionModuleRelationDO.class, o -> { // 等会查询到
           o.setProcessDefinitionId(null);
           o.setProcessDefinitionExtId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       processDefinitionModuleRelationMapper.insert(dbProcessDefinitionModuleRelation);
       // 测试 processDefinitionId 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setProcessDefinitionId(null)));
       // 测试 processDefinitionExtId 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setProcessDefinitionExtId(null)));
       // 测试 eqpId 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmProcessDefinitionModuleRelationPageReqVO reqVO = new BpmProcessDefinitionModuleRelationPageReqVO();
       reqVO.setProcessDefinitionId(null);
       reqVO.setProcessDefinitionExtId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<BpmProcessDefinitionModuleRelationDO> pageResult = processDefinitionModuleRelationService.getProcessDefinitionModuleRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbProcessDefinitionModuleRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProcessDefinitionModuleRelationList() {
       // mock 数据
       BpmProcessDefinitionModuleRelationDO dbProcessDefinitionModuleRelation = randomPojo(BpmProcessDefinitionModuleRelationDO.class, o -> { // 等会查询到
           o.setProcessDefinitionId(null);
           o.setProcessDefinitionExtId(null);
           o.setEqpId(null);
           o.setEqpName(null);
           o.setCreateTime(null);
       });
       processDefinitionModuleRelationMapper.insert(dbProcessDefinitionModuleRelation);
       // 测试 processDefinitionId 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setProcessDefinitionId(null)));
       // 测试 processDefinitionExtId 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setProcessDefinitionExtId(null)));
       // 测试 eqpId 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setEqpId(null)));
       // 测试 eqpName 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setEqpName(null)));
       // 测试 createTime 不匹配
       processDefinitionModuleRelationMapper.insert(cloneIgnoreId(dbProcessDefinitionModuleRelation, o -> o.setCreateTime(null)));
       // 准备参数
       BpmProcessDefinitionModuleRelationExportReqVO reqVO = new BpmProcessDefinitionModuleRelationExportReqVO();
       reqVO.setProcessDefinitionId(null);
       reqVO.setProcessDefinitionExtId(null);
       reqVO.setEqpId(null);
       reqVO.setEqpName(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<BpmProcessDefinitionModuleRelationDO> list = processDefinitionModuleRelationService.getProcessDefinitionModuleRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbProcessDefinitionModuleRelation, list.get(0));
    }

}
