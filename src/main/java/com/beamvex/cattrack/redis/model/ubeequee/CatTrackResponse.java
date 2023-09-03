package com.beamvex.cattrack.redis.model.ubeequee;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Document(indexName = "cattrack")
public class CatTrackResponse {

  // import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
  // import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
  /*
   * ObjectMapper om = new ObjectMapper(); Root root = om.readValue(myJsonString,
   * Root.class);
   */

  @Id private String id;
  public Datum data[];
  public String message;
  public int status;

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public Datum[] getData() {
    return data;
  }

  public void setData(Datum[] data) {
    this.data = data;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public int getStatus() {
    return status;
  }

  public void setStatus(int status) {
    this.status = status;
  }
}
