package com.jon.custspringbootai.custconfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.alibaba.cloud.ai.memory.redis.RedisChatMemoryRepository;

@Configuration
public class CustMemConfig {
    @Value("${spring.ai.memory.redis.host}")
	private String redisHost;
	@Value("${spring.ai.memory.redis.port}")
	private int redisPort;
	@Value("${spring.ai.memory.redis.password}")
	private String redisPassword;
	@Value("${spring.ai.memory.redis.timeout}")
	private int redisTimeout;
	@Value("${spring.ai.memory.redis.db}")
	private int redisDb;

    @Bean
	public RedisChatMemoryRepository redisChatMemoryRepository() {
		return RedisChatMemoryRepository.builder()
				.host(redisHost)
				.port(redisPort)
				.password(redisPassword)
				.timeout(redisTimeout)
				.build();
	}
}
