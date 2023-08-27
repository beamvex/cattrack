package com.beamvex.cattrack.redis;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisPassword;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

@Configuration
public class RedisConfig {
	
	@Value("${redisHost}")
	private String redisHost;
	
	@Value("${redisPort}")
	private Integer redisPort;
	
	@Value("${redisPassword}")
	private String redisPassword;
	
	Logger logger = LoggerFactory.getLogger(getClass());
	
	public RedisConfig() {
		logger.info("############### Loading Redis Config");
	}

	@Bean
	JedisConnectionFactory jedisConnectionFactory() {
		
		RedisStandaloneConfiguration redisStandaloneConfiguration = new RedisStandaloneConfiguration(redisHost, redisPort);
	    redisStandaloneConfiguration.setPassword(RedisPassword.of(redisPassword));
	    
		JedisConnectionFactory jedisConFactory = new JedisConnectionFactory(redisStandaloneConfiguration);
	    
	    return jedisConFactory;
	}

	@Bean
	public RedisTemplate<String, Object> redisTemplate() {
	    RedisTemplate<String, Object> template = new RedisTemplate<>();
	    template.setConnectionFactory(jedisConnectionFactory());
	    return template;
	}
	
}
