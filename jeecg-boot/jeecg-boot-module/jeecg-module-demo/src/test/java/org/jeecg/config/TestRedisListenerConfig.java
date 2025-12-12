package org.jeecg.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;

/**
 * 测试专用的Redis监听器配置类
 * 用于禁用Redis消息监听器，避免测试时连接Redis服务器
 */
@TestConfiguration
public class TestRedisListenerConfig {

    @Bean
    @Primary
    public RedisMessageListenerContainer redisMessageListenerContainer(RedisConnectionFactory connectionFactory) {
        // 创建一个完全禁用的Redis监听器容器，避免测试时连接Redis服务器
        RedisMessageListenerContainer container = new RedisMessageListenerContainer() {
            @Override
            public void start() {
                // 完全禁用启动，避免任何Redis连接尝试
            }
            
            @Override
            public void stop() {
                // 禁用停止操作
            }
            
            @Override
            public boolean isRunning() {
                return false; // 始终返回未运行状态
            }
        };
        container.setConnectionFactory(connectionFactory);
        return container;
    }
}