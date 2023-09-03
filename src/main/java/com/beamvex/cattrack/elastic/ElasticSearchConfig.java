package com.beamvex.cattrack.elastic;

import org.elasticsearch.client.RestHighLevelClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.RestClients;
import org.springframework.data.elasticsearch.config.AbstractElasticsearchConfiguration;

@Configuration
public class ElasticSearchConfig extends AbstractElasticsearchConfiguration {

  @Value("${redisHost}")
  private String redisHost;

  @Value("${redisPort}")
  private Integer redisPort;

  @Value("${redisPassword}")
  private String redisPassword;

  Logger logger = LoggerFactory.getLogger(getClass());

  public ElasticSearchConfig() {
    logger.info("############### Loading Redis Config");
  }

  @Bean
  @Override
  public RestHighLevelClient elasticsearchClient() {
    ClientConfiguration clientConfiguration =
        ClientConfiguration.builder().connectedTo("localhost:9200").build();

    return RestClients.create(clientConfiguration).rest();
  }
}
