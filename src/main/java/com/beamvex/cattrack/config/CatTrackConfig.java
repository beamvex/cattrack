package com.beamvex.cattrack.config;

import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import com.beamvex.cattrack.redis.model.cats.Cat;

@Component
@ConfigurationProperties
public class CatTrackConfig {

  private String elasticSearchUsername;
  private String elasticSearchHost;
  private String elasticSearchPort;

  private String mitmHost;
  private String mitmPort;
  private String mitmProtocol;
  private String mitmFlowsPath;
  private String mitmRootPath;
  private String mitmResponseContent;

  private String mitmFlowDeletePath;

  private String filterHost;

  private Map<String, Cat> cats;

  public Map<String, Cat> getCats() {
    return cats;
  }

  public void setCats(Map<String, Cat> cats) {
    this.cats = cats;
  }

  public String getFilterHost() {
    return filterHost;
  }

  public void setFilterHost(String filterHost) {
    this.filterHost = filterHost;
  }

  public String getElasticSearchUsername() {
    return elasticSearchUsername;
  }

  public void setElasticSearchUsername(String elasticSearchUsername) {
    this.elasticSearchUsername = elasticSearchUsername;
  }

  public String getElasticSearchHost() {
    return elasticSearchHost;
  }

  public void setElasticSearchHost(String elasticSearchHost) {
    this.elasticSearchHost = elasticSearchHost;
  }

  public String getElasticSearchPort() {
    return elasticSearchPort;
  }

  public void setElasticSearchPort(String elasticSearchPort) {
    this.elasticSearchPort = elasticSearchPort;
  }

  public String getMitmHost() {
    return mitmHost;
  }

  public void setMitmHost(String mitmHost) {
    this.mitmHost = mitmHost;
  }

  public String getMitmPort() {
    return mitmPort;
  }

  public void setMitmPort(String mitmPort) {
    this.mitmPort = mitmPort;
  }

  public String getMitmProtocol() {
    return mitmProtocol;
  }

  public void setMitmProtocol(String mitmProtocol) {
    this.mitmProtocol = mitmProtocol;
  }

  public String getMitmFlowsPath() {
    return mitmFlowsPath;
  }

  public void setMitmFlowsPath(String mitmFlowsPath) {
    this.mitmFlowsPath = mitmFlowsPath;
  }

  public String getMitmRootPath() {
    return mitmRootPath;
  }

  public void setMitmRootPath(String mitmRootPath) {
    this.mitmRootPath = mitmRootPath;
  }

  public String getMitmResponseContent() {
    return mitmResponseContent;
  }

  public void setMitmResponseContent(String mitmResponseContent) {
    this.mitmResponseContent = mitmResponseContent;
  }

  public String getMitmFlowDeletePath() {
    return mitmFlowDeletePath;
  }

  public void setMitmFlowDeletePath(String mitmFlowDeletePath) {
    this.mitmFlowDeletePath = mitmFlowDeletePath;
  }
}
