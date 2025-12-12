package org.jeecg.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;

/**
 * 测试专用的Redis配置类
 * 提供一个模拟的Redis连接工厂，避免在测试时连接真实的Redis服务器
 */
@TestConfiguration
public class TestRedisConfig {

    @Bean
    @Primary
    public RedisConnectionFactory redisConnectionFactory() {
        // 创建一个配置为不连接真实Redis的LettuceConnectionFactory
        LettuceConnectionFactory factory = new LettuceConnectionFactory();
        factory.setHostName("127.0.0.1");
        factory.setPort(6380);  // 使用不存在的端口
        factory.setDatabase(0);
        factory.setTimeout(1);  // 极短超时时间
        factory.setShareNativeConnection(false);
        // 不初始化连接池，避免连接问题
        return factory;
    }
    
    @Bean
    public LettuceConnectionFactory lettuceConnectionFactory() {
        // 显式提供LettuceConnectionFactory bean，满足可能按类型注入的需求
        LettuceConnectionFactory factory = new LettuceConnectionFactory();
        factory.setHostName("127.0.0.1");
        factory.setPort(6380);
        factory.setDatabase(0);
        factory.setTimeout(1);
        factory.setShareNativeConnection(false);
        return factory;
    }
}