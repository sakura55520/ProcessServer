package com.cczn.pms.framework.idempotent.config;

import com.cczn.pms.framework.idempotent.core.aop.IdempotentAspect;
import com.cczn.pms.framework.idempotent.core.keyresolver.IdempotentKeyResolver;
import com.cczn.pms.framework.idempotent.core.keyresolver.impl.DefaultIdempotentKeyResolver;
import com.cczn.pms.framework.idempotent.core.keyresolver.impl.ExpressionIdempotentKeyResolver;
import com.cczn.pms.framework.idempotent.core.redis.IdempotentRedisDAO;
import com.cczn.pms.framework.redis.config.PmsRedisAutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

@AutoConfiguration(after = PmsRedisAutoConfiguration.class)
public class YudaoIdempotentConfiguration {

    @Bean
    public IdempotentAspect idempotentAspect(List<IdempotentKeyResolver> keyResolvers, IdempotentRedisDAO idempotentRedisDAO) {
        return new IdempotentAspect(keyResolvers, idempotentRedisDAO);
    }

    @Bean
    public IdempotentRedisDAO idempotentRedisDAO(StringRedisTemplate stringRedisTemplate) {
        return new IdempotentRedisDAO(stringRedisTemplate);
    }

    // ========== 各种 IdempotentKeyResolver Bean ==========

    @Bean
    public DefaultIdempotentKeyResolver defaultIdempotentKeyResolver() {
        return new DefaultIdempotentKeyResolver();
    }

    @Bean
    public ExpressionIdempotentKeyResolver expressionIdempotentKeyResolver() {
        return new ExpressionIdempotentKeyResolver();
    }

}
