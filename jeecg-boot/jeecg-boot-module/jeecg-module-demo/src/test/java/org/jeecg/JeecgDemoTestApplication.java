package org.jeecg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.websocket.servlet.WebSocketServletAutoConfiguration;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;
import org.jeecg.config.WebSocketConfig;
import org.jeecg.config.TestRedisConfig;
import org.jeecg.config.TestRedisListenerConfig;
import org.jeecg.config.TestShiroConfig;

@SpringBootApplication(exclude = {
    WebSocketServletAutoConfiguration.class,
    RedisAutoConfiguration.class,
    RedisRepositoriesAutoConfiguration.class
})
@ComponentScan(
        basePackages = "org.jeecg",
        excludeFilters = {
                @ComponentScan.Filter(
                        type = FilterType.ASSIGNABLE_TYPE,
                        classes = WebSocketConfig.class
                ),
                @ComponentScan.Filter(
                        type = FilterType.ASSIGNABLE_TYPE,
                        classes = org.jeecg.config.shiro.ShiroConfig.class
                ),

        }
)
@Import({TestRedisConfig.class, TestRedisListenerConfig.class, TestShiroConfig.class})
public class JeecgDemoTestApplication {
    public static void main(String[] args) {
        SpringApplication.run(JeecgDemoTestApplication.class, args);
    }
}