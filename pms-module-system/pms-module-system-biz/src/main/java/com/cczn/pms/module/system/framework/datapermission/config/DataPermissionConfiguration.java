package com.cczn.pms.module.system.framework.datapermission.config;

import com.cczn.pms.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import com.cczn.pms.module.system.dal.dataobject.dept.DeptDO;
import com.cczn.pms.module.system.dal.dataobject.user.AdminUserDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * system 模块的数据权限 Configuration
 *
 * PMS
 */
@Configuration(proxyBeanMethods = false)
public class DataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer sysDeptDataPermissionRuleCustomizer() {
        return rule -> {
            // dept
            rule.addDeptColumn(AdminUserDO.class);
            rule.addDeptColumn(DeptDO.class, "id");
            rule.addDeptColumn("bpm_process_instance_user_relation", "dept_id");
            // user
            rule.addUserColumn(AdminUserDO.class, "id");
            rule.addUserColumn("bpm_process_instance_user_relation", "user_id");
        };
    }

}
