package com.cczn.pms.module.notification.service.notificationinstance;

import com.cczn.pms.framework.common.pojo.PageResult;
import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.NotificationInstanceExportReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.NotificationInstancePageReqVO;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.NotificationInstanceRespVO;
import com.cczn.pms.module.notification.controller.admin.notificationinstance.vo.NotificationInstanceUpdateReqVO;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.dal.mysql.notificationinstance.NotificationInstanceMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.HashMap;
import java.util.List;
import javax.annotation.Resource;

import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.AssertUtils.assertServiceException;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomLongId;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.INSTANCE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link NotificationInstanceServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(NotificationInstanceServiceImpl.class)
public class NotificationInstanceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private NotificationInstanceServiceImpl instanceService;

    @Resource
    private NotificationInstanceMapper instanceMapper;

    @Test
    public void testCreateInstance_success() {
        // 准备参数
        NotificationTemplateDO reqVO = randomPojo(NotificationTemplateDO.class);

        // 调用
        NotificationInstanceDO instanceId = instanceService.createInstance(reqVO, new HashMap<>());
        // 断言
        assertNotNull(instanceId);
        // 校验记录的属性是否正确
        NotificationInstanceDO instance = instanceMapper.selectById(instanceId);
        assertPojoEquals(reqVO, instance);
    }

    @Test
    public void testUpdateInstance_success() {
        // mock 数据
        NotificationInstanceDO dbInstance = randomPojo(NotificationInstanceDO.class);
        instanceMapper.insert(dbInstance);// @Sql: 先插入出一条存在的数据
        // 准备参数
        NotificationInstanceUpdateReqVO reqVO = randomPojo(NotificationInstanceUpdateReqVO.class, o -> {
            o.setId(dbInstance.getId()); // 设置更新的 ID
        });

        // 调用
        instanceService.updateInstance(reqVO);
        // 校验是否更新正确
        NotificationInstanceDO instance = instanceMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, instance);
    }

    @Test
    public void testUpdateInstance_notExists() {
        // 准备参数
        NotificationInstanceUpdateReqVO reqVO = randomPojo(NotificationInstanceUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> instanceService.updateInstance(reqVO), INSTANCE_NOT_EXISTS);
    }

    @Test
    public void testDeleteInstance_success() {
        // mock 数据
        NotificationInstanceDO dbInstance = randomPojo(NotificationInstanceDO.class);
        instanceMapper.insert(dbInstance);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInstance.getId();

        // 调用
        instanceService.deleteInstance(id);
        // 校验数据不存在了
        assertNull(instanceMapper.selectById(id));
    }

    @Test
    public void testDeleteInstance_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> instanceService.deleteInstance(id), INSTANCE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInstancePage() {
        // mock 数据
        NotificationInstanceDO dbInstance = randomPojo(NotificationInstanceDO.class, o -> { // 等会查询到
            o.setEventName(null);
            o.setEventKey(null);
            o.setTemplateId(null);
            o.setTemplateParams(null);
            o.setAckStatus(null);
            o.setAckTime(null);
            o.setCreateTime(null);
            o.setTemplateRendered(null);
            o.setTemplateContent(null);
            o.setAckUserId(null);
        });
        instanceMapper.insert(dbInstance);
        // 测试 eventName 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setEventName(null)));
        // 测试 eventKey 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setEventKey(null)));
        // 测试 templateId 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateId(null)));
        // 测试 templateParams 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateParams(null)));
        // 测试 ackStatus 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setAckStatus(null)));
        // 测试 ackTime 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setAckTime(null)));
        // 测试 createTime 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setCreateTime(null)));
        // 测试 templateRendered 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateRendered(null)));
        // 测试 templateContent 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateContent(null)));
        // 测试 ackUserId 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setAckUserId(null)));
        // 准备参数
        NotificationInstancePageReqVO reqVO = new NotificationInstancePageReqVO();
        reqVO.setEventName(null);
        reqVO.setEventKey(null);
        reqVO.setTemplateId(null);
        reqVO.setTemplateParams(null);
        reqVO.setAckStatus(null);
        reqVO.setAckTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setTemplateRendered(null);
        reqVO.setTemplateContent(null);
        reqVO.setAckUserId(null);

        // 调用
        PageResult<NotificationInstanceRespVO> pageResult = instanceService.getInstancePage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbInstance, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInstanceList() {
        // mock 数据
        NotificationInstanceDO dbInstance = randomPojo(NotificationInstanceDO.class, o -> { // 等会查询到
            o.setEventName(null);
            o.setEventKey(null);
            o.setTemplateId(null);
            o.setTemplateParams(null);
            o.setAckStatus(null);
            o.setAckTime(null);
            o.setCreateTime(null);
            o.setTemplateRendered(null);
            o.setTemplateContent(null);
            o.setAckUserId(null);
        });
        instanceMapper.insert(dbInstance);
        // 测试 eventName 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setEventName(null)));
        // 测试 eventKey 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setEventKey(null)));
        // 测试 templateId 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateId(null)));
        // 测试 templateParams 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateParams(null)));
        // 测试 ackStatus 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setAckStatus(null)));
        // 测试 ackTime 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setAckTime(null)));
        // 测试 createTime 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setCreateTime(null)));
        // 测试 templateRendered 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateRendered(null)));
        // 测试 templateContent 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setTemplateContent(null)));
        // 测试 ackUserId 不匹配
        instanceMapper.insert(cloneIgnoreId(dbInstance, o -> o.setAckUserId(null)));
        // 准备参数
        NotificationInstanceExportReqVO reqVO = new NotificationInstanceExportReqVO();
        reqVO.setEventName(null);
        reqVO.setEventKey(null);
        reqVO.setTemplateId(null);
        reqVO.setTemplateParams(null);
        reqVO.setAckStatus(null);
        reqVO.setAckTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setTemplateRendered(null);
        reqVO.setTemplateContent(null);
        reqVO.setAckUserId(null);

        // 调用
        List<NotificationInstanceDO> list = instanceService.getInstanceList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbInstance, list.get(0));
    }

}
