package com.cczn.pms.module.notification.service.notificationinstanceuserrelation;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.notification.dal.mysql.notificationinstanceuserrelation.NotificationInstanceUserRelationMapper;
import org.springframework.context.annotation.Import;

import javax.annotation.Resource;

/**
 * {@link NotificationInstanceUserRelationServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(NotificationInstanceUserRelationServiceImpl.class)
public class NotificationInstanceUserRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private NotificationInstanceUserRelationServiceImpl instanceUserRelationService;

    @Resource
    private NotificationInstanceUserRelationMapper instanceUserRelationMapper;

}
