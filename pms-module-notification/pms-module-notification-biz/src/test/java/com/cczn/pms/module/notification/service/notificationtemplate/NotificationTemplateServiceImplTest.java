package com.cczn.pms.module.notification.service.notificationtemplate;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import javax.annotation.Resource;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;

import com.cczn.pms.module.notification.controller.admin.notificationtemplate.vo.*;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.dal.mysql.notificationtemplate.NotificationTemplateMapper;
import com.cczn.pms.framework.common.pojo.PageResult;

import javax.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.*;
import static com.cczn.pms.framework.test.core.util.AssertUtils.*;
import static com.cczn.pms.framework.test.core.util.RandomUtils.*;
import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.*;
import static com.cczn.pms.framework.common.util.object.ObjectUtils.*;
import static com.cczn.pms.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link NotificationTemplateServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(NotificationTemplateServiceImpl.class)
public class NotificationTemplateServiceImplTest extends BaseDbUnitTest {

    @Resource
    private NotificationTemplateServiceImpl templateService;

    @Resource
    private NotificationTemplateMapper templateMapper;

    @Test
    public void testCreateTemplate_success() {
        // 准备参数
        NotificationTemplateCreateReqVO reqVO = randomPojo(NotificationTemplateCreateReqVO.class);

        // 调用
        Long templateId = templateService.createTemplate(reqVO);
        // 断言
        assertNotNull(templateId);
        // 校验记录的属性是否正确
        NotificationTemplateDO template = templateMapper.selectById(templateId);
        assertPojoEquals(reqVO, template);
    }

    @Test
    public void testUpdateTemplate_success() {
        // mock 数据
        NotificationTemplateDO dbTemplate = randomPojo(NotificationTemplateDO.class);
        templateMapper.insert(dbTemplate);// @Sql: 先插入出一条存在的数据
        // 准备参数
        NotificationTemplateUpdateReqVO reqVO = randomPojo(NotificationTemplateUpdateReqVO.class, o -> {
            o.setId(dbTemplate.getId()); // 设置更新的 ID
        });

        // 调用
        templateService.updateTemplate(reqVO);
        // 校验是否更新正确
        NotificationTemplateDO template = templateMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, template);
    }

    @Test
    public void testUpdateTemplate_notExists() {
        // 准备参数
        NotificationTemplateUpdateReqVO reqVO = randomPojo(NotificationTemplateUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> templateService.updateTemplate(reqVO), TEMPLATE_NOT_EXISTS);
    }

    @Test
    public void testDeleteTemplate_success() {
        // mock 数据
        NotificationTemplateDO dbTemplate = randomPojo(NotificationTemplateDO.class);
        templateMapper.insert(dbTemplate);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbTemplate.getId();

        // 调用
        templateService.deleteTemplate(id);
       // 校验数据不存在了
       assertNull(templateMapper.selectById(id));
    }

    @Test
    public void testDeleteTemplate_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> templateService.deleteTemplate(id), TEMPLATE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTemplatePage() {
       // mock 数据
       NotificationTemplateDO dbTemplate = randomPojo(NotificationTemplateDO.class, o -> { // 等会查询到
           o.setTemplate(null);
           o.setEventName(null);
           o.setEventKey(null);
           o.setEnable(null);
           o.setCreateTime(null);
       });
       templateMapper.insert(dbTemplate);
       // 测试 template 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setTemplate(null)));
       // 测试 eventName 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setEventName(null)));
       // 测试 eventKey 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setEventKey(null)));
       // 测试 enable 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setEnable(null)));
       // 测试 createTime 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setCreateTime(null)));
       // 准备参数
       NotificationTemplatePageReqVO reqVO = new NotificationTemplatePageReqVO();
       reqVO.setTemplate(null);
       reqVO.setEventName(null);
       reqVO.setEventKey(null);
       reqVO.setEnable(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<NotificationTemplateDO> pageResult = templateService.getTemplatePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbTemplate, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTemplateList() {
       // mock 数据
       NotificationTemplateDO dbTemplate = randomPojo(NotificationTemplateDO.class, o -> { // 等会查询到
           o.setTemplate(null);
           o.setEventName(null);
           o.setEventKey(null);
           o.setEnable(null);
           o.setCreateTime(null);
       });
       templateMapper.insert(dbTemplate);
       // 测试 template 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setTemplate(null)));
       // 测试 eventName 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setEventName(null)));
       // 测试 eventKey 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setEventKey(null)));
       // 测试 enable 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setEnable(null)));
       // 测试 createTime 不匹配
       templateMapper.insert(cloneIgnoreId(dbTemplate, o -> o.setCreateTime(null)));
       // 准备参数
       NotificationTemplateExportReqVO reqVO = new NotificationTemplateExportReqVO();
       reqVO.setTemplate(null);
       reqVO.setEventName(null);
       reqVO.setEventKey(null);
       reqVO.setEnable(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<NotificationTemplateDO> list = templateService.getTemplateList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbTemplate, list.get(0));
    }

}
