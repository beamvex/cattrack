package com.beamvex.cattrack.redis.model.ubeequee;

public class CatTrackResponse {

  // import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
  // import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
  /*
   * ObjectMapper om = new ObjectMapper(); Root root = om.readValue(myJsonString,
   * Root.class);
   */

  public Datum data[];
  public String message;
  public int status;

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
