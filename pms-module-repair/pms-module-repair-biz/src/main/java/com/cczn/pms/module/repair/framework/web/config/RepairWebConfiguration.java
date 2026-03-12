package com.cczn.pms.module.repair.framework.web.config;

import com.cczn.pms.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * system 模块的 web 组件的 Configuration
 * <p>
 * PMS
 */
@Configuration(proxyBeanMethods = false)
public class RepairWebConfiguration {

    /**
     * system 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi repairGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("repair");
    }

}
