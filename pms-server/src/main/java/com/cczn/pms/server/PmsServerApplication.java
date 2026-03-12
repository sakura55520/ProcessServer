package com.cczn.pms.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

/**
 * 项目的启动类
 * <p>
 * 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
 * 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
 * 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
 *
 * @author PMS源码
 */
@SuppressWarnings("SpringComponentScan") // 忽略 IDEA 无法识别 ${yudao.info.base-package}
@SpringBootApplication(
        scanBasePackages = {"${pms.info.base-package}.server", "${pms.info" + ".base-package}.module"}
)
public class PmsServerApplication {

    public static void main(String[] args) {
        // 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章

        SpringApplication.run(PmsServerApplication.class, args);
//        new SpringApplicationBuilder(YudaoServerApplication.class)
//                .applicationStartup(new BufferingApplicationStartup(20480))
//                .run(args);

        // 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://www.cczn.cc/quick-start/ 文章
    }

}
