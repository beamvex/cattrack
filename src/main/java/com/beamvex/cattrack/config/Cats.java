package com.beamvex.cattrack.config;

import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties
public class Cats {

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
}
