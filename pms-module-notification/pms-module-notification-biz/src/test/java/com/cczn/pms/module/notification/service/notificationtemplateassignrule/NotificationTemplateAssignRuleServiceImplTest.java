//package com.cczn.pms.module.notification.service.notificationtemplateassignrule;
//
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import javax.annotation.Resource;
//
//import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
//
//import com.cczn.pms.module.notification.controller.admin.notificationtemplateassignrule.vo.*;
//import com.cczn.pms.module.notification.dal.dataobject.notificationtemplateassignrule.NotificationTemplateAssignRuleDO;
//import com.cczn.pms.module.notification.dal.mysql.notificationtemplateassignrule.NotificationTemplateAssignRuleMapper;
//import com.cczn.pms.framework.common.pojo.PageResult;
//
//import javax.annotation.Resource;
//import org.springframework.context.annotation.Import;
//import java.util.*;
//import java.time.LocalDateTime;
//
//import static cn.hutool.core.util.RandomUtil.*;
//import static com.cczn.pms.module.notification.enums.ErrorCodeConstants.*;
//import static com.cczn.pms.framework.test.core.util.AssertUtils.*;
//import static com.cczn.pms.framework.test.core.util.RandomUtils.*;
//import static com.cczn.pms.framework.common.util.date.LocalDateTimeUtils.*;
//import static com.cczn.pms.framework.common.util.object.ObjectUtils.*;
//import static com.cczn.pms.framework.common.util.date.DateUtils.*;
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
///**
// * {@link NotificationTemplateAssignRuleServiceImpl} 的单元测试类
// *
// * @author 管理员
// */
//@Import(NotificationTemplateAssignRuleServiceImpl.class)
//public class NotificationTemplateAssignRuleServiceImplTest extends BaseDbUnitTest {
//
//    @Resource
//    private NotificationTemplateAssignRuleServiceImpl templateAssignRuleService;
//
//    @Resource
//    private NotificationTemplateAssignRuleMapper templateAssignRuleMapper;
//
//    @Test
//    public void testCreateTemplateAssignRule_success() {
//        // 准备参数
//        NotificationTemplateAssignRuleCreateReqVO reqVO = randomPojo(NotificationTemplateAssignRuleCreateReqVO.class);
//
//        // 调用
//        Long templateAssignRuleId = templateAssignRuleService.createTemplateAssignRule(reqVO);
//        // 断言
//        assertNotNull(templateAssignRuleId);
//        // 校验记录的属性是否正确
//        NotificationTemplateAssignRuleDO templateAssignRule = templateAssignRuleMapper.selectById(templateAssignRuleId);
//        assertPojoEquals(reqVO, templateAssignRule);
//    }
//
//    @Test
//    public void testUpdateTemplateAssignRule_success() {
//        // mock 数据
//        NotificationTemplateAssignRuleDO dbTemplateAssignRule = randomPojo(NotificationTemplateAssignRuleDO.class);
//        templateAssignRuleMapper.insert(dbTemplateAssignRule);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        NotificationTemplateAssignRuleUpdateReqVO reqVO = randomPojo(NotificationTemplateAssignRuleUpdateReqVO.class, o -> {
//            o.setId(dbTemplateAssignRule.getId()); // 设置更新的 ID
//        });
//
//        // 调用
//        templateAssignRuleService.updateTemplateAssignRule(reqVO);
//        // 校验是否更新正确
//        NotificationTemplateAssignRuleDO templateAssignRule = templateAssignRuleMapper.selectById(reqVO.getId()); // 获取最新的
//        assertPojoEquals(reqVO, templateAssignRule);
//    }
//
//    @Test
//    public void testUpdateTemplateAssignRule_notExists() {
//        // 准备参数
//        NotificationTemplateAssignRuleUpdateReqVO reqVO = randomPojo(NotificationTemplateAssignRuleUpdateReqVO.class);
//
//        // 调用, 并断言异常
//        assertServiceException(() -> templateAssignRuleService.updateTemplateAssignRule(reqVO), TEMPLATE_ASSIGN_RULE_NOT_EXISTS);
//    }
//
//    @Test
//    public void testDeleteTemplateAssignRule_success() {
//        // mock 数据
//        NotificationTemplateAssignRuleDO dbTemplateAssignRule = randomPojo(NotificationTemplateAssignRuleDO.class);
//        templateAssignRuleMapper.insert(dbTemplateAssignRule);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        Long id = dbTemplateAssignRule.getId();
//
//        // 调用
//        templateAssignRuleService.deleteTemplateAssignRule(id);
//       // 校验数据不存在了
//       assertNull(templateAssignRuleMapper.selectById(id));
//    }
//
//    @Test
//    public void testDeleteTemplateAssignRule_notExists() {
//        // 准备参数
//        Long id = randomLongId();
//
//        // 调用, 并断言异常
//        assertServiceException(() -> templateAssignRuleService.deleteTemplateAssignRule(id), TEMPLATE_ASSIGN_RULE_NOT_EXISTS);
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetTemplateAssignRulePage() {
//       // mock 数据
//       NotificationTemplateAssignRuleDO dbTemplateAssignRule = randomPojo(NotificationTemplateAssignRuleDO.class, o -> { // 等会查询到
//           o.setTemplateId(null);
//           o.setType(null);
//           o.setOptions(null);
//           o.setCreateTime(null);
//           o.setEventKey(null);
//           o.setChannelKey(null);
//           o.setTimeEventKey(null);
//           o.setTimeEventValue(null);
//       });
//       templateAssignRuleMapper.insert(dbTemplateAssignRule);
//       // 测试 templateId 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setTemplateId(null)));
//       // 测试 type 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setType(null)));
//       // 测试 options 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setOptions(null)));
//       // 测试 createTime 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setCreateTime(null)));
//       // 测试 eventKey 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setEventKey(null)));
//       // 测试 channelKey 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setChannelKey(null)));
//       // 测试 timeEventKey 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setTimeEventKey(null)));
//       // 测试 timeEventValue 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setTimeEventValue(null)));
//       // 准备参数
//       NotificationTemplateAssignRulePageReqVO reqVO = new NotificationTemplateAssignRulePageReqVO();
//       reqVO.setTemplateId(null);
//       reqVO.setType(null);
//       reqVO.setOptions(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setEventKey(null);
//       reqVO.setChannelKey(null);
//       reqVO.setTimeEventKey(null);
//       reqVO.setTimeEventValue(null);
//
//       // 调用
//       PageResult<NotificationTemplateAssignRuleDO> pageResult = templateAssignRuleService.getTemplateAssignRulePage(reqVO);
//       // 断言
//       assertEquals(1, pageResult.getTotal());
//       assertEquals(1, pageResult.getList().size());
//       assertPojoEquals(dbTemplateAssignRule, pageResult.getList().get(0));
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetTemplateAssignRuleList() {
//       // mock 数据
//       NotificationTemplateAssignRuleDO dbTemplateAssignRule = randomPojo(NotificationTemplateAssignRuleDO.class, o -> { // 等会查询到
//           o.setTemplateId(null);
//           o.setType(null);
//           o.setOptions(null);
//           o.setCreateTime(null);
//           o.setEventKey(null);
//           o.setChannelKey(null);
//           o.setTimeEventKey(null);
//           o.setTimeEventValue(null);
//       });
//       templateAssignRuleMapper.insert(dbTemplateAssignRule);
//       // 测试 templateId 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setTemplateId(null)));
//       // 测试 type 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setType(null)));
//       // 测试 options 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setOptions(null)));
//       // 测试 createTime 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setCreateTime(null)));
//       // 测试 eventKey 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setEventKey(null)));
//       // 测试 channelKey 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setChannelKey(null)));
//       // 测试 timeEventKey 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setTimeEventKey(null)));
//       // 测试 timeEventValue 不匹配
//       templateAssignRuleMapper.insert(cloneIgnoreId(dbTemplateAssignRule, o -> o.setTimeEventValue(null)));
//       // 准备参数
//       NotificationTemplateAssignRuleExportReqVO reqVO = new NotificationTemplateAssignRuleExportReqVO();
//       reqVO.setTemplateId(null);
//       reqVO.setType(null);
//       reqVO.setOptions(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setEventKey(null);
//       reqVO.setChannelKey(null);
//       reqVO.setTimeEventKey(null);
//       reqVO.setTimeEventValue(null);
//
//       // 调用
//       List<NotificationTemplateAssignRuleDO> list = templateAssignRuleService.getTemplateAssignRuleList(reqVO);
//       // 断言
//       assertEquals(1, list.size());
//       assertPojoEquals(dbTemplateAssignRule, list.get(0));
//    }
//
//}
