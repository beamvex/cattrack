package com.beamvex.cattrack.elastic;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.text.StringSubstitutor;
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

  @Value("${elasticSearchHost}")
  private String elasticSearchHost;

  @Value("${elasticSearchPort}")
  private String elasticSearchPort;

  @Value("${elasticSearchPassword}")
  private String elasticSearchPassword;

  @Value("${elasticSearchUsername}")
  private String elasticSearchUsername;

  Logger logger = LoggerFactory.getLogger(getClass());

  public ElasticSearchConfig() {
    logger.info("############### Loading elasticSearch Config");
  }

  @Bean
  @Override
  public RestHighLevelClient elasticsearchClient() {

    Map<String, String> attrs = new HashMap<>();
    attrs.put("elasticSearchHost", elasticSearchHost);
    attrs.put("elasticSearchPort", elasticSearchPort);
    StringSubstitutor sub = new StringSubstitutor(attrs);

    ClientConfiguration clientConfiguration =
        ClientConfiguration.builder()
            .connectedTo(sub.replace("${elasticSearchHost}:${elasticSearchPort}"))
            .withBasicAuth(elasticSearchUsername, elasticSearchPassword)
            .build();

    return RestClients.create(clientConfiguration).rest();
  }
}
