package com.cczn.pms.module.notification.service.notificationutil.notificationinstance;

import com.cczn.pms.framework.test.core.ut.BaseDbUnitTest;
import com.cczn.pms.module.notification.dal.dataobject.notificationinstance.NotificationInstanceDO;
import com.cczn.pms.module.notification.dal.dataobject.notificationtemplate.NotificationTemplateDO;
import com.cczn.pms.module.notification.service.notificationinstance.NotificationInstanceServiceImpl;
import com.cczn.pms.module.notification.service.notificationutil.NotificationUtilService;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Resource;

import static com.cczn.pms.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.cczn.pms.framework.test.core.util.RandomUtils.randomPojo;
import static com.cczn.pms.module.notification.service.notificationutil.NotificationUtilServiceImpl.render;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * {@link NotificationInstanceServiceImpl} 的单元测试类
 *
 * @author 管理员
 */
@Import(NotificationInstanceServiceImpl.class)
public class NotificationUtilServiceImplTest extends BaseDbUnitTest {

    @Resource
    private NotificationUtilService notificationUtilService;


    @Test
    public void testCreateInstance_success() {
        Map<String, Object> params = new HashMap<>();
        params.put("name", "NAME");
        String res = render("$name ${name} #name #{name}", params);
        System.out.println(res);
    }

    public static void main(String[] args) {
        Map<String, Object> params = new HashMap<>();
        params.put("name", "NAME1");
        params.put("name2","NAME2");
        String res = render("$name ${name} #name #{name} ${name3} #{name3} #{name3:NAME3} " +
                        "${name4:NAME4}",
                params);
//        String res = render("$name ${name} #name #{name}", params);
        System.out.println(res);
    }

}
