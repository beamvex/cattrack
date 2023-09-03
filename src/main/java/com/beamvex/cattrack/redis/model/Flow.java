package com.beamvex.cattrack.redis.model;

import java.io.Serializable;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Document(indexName = "flows")
public class Flow implements Serializable {

  /** */
  private static final long serialVersionUID = 7512773021726870850L;

  @Id private String id;
  private boolean intercepted;
  private Object is_replay;
  private String type;
  private boolean modified;
  private String marked;
  private String comment;
  private double timestamp_created;
  private ClientConn client_conn;
  private ServerConn server_conn;
  private Request request;
  private Response response;
  private Error error;

  public Error getError() {
    return error;
  }

  public void setError(Error error) {
    this.error = error;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public boolean isIntercepted() {
    return intercepted;
  }

  public void setIntercepted(boolean intercepted) {
    this.intercepted = intercepted;
  }

  public Object getIs_replay() {
    return is_replay;
  }

  public void setIs_replay(Object is_replay) {
    this.is_replay = is_replay;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public boolean isModified() {
    return modified;
  }

  public void setModified(boolean modified) {
    this.modified = modified;
  }

  public String getMarked() {
    return marked;
  }

  public void setMarked(String marked) {
    this.marked = marked;
  }

  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public double getTimestamp_created() {
    return timestamp_created;
  }

  public void setTimestamp_created(double timestamp_created) {
    this.timestamp_created = timestamp_created;
  }

  public ClientConn getClient_conn() {
    return client_conn;
  }

  public void setClient_conn(ClientConn client_conn) {
    this.client_conn = client_conn;
  }

  public ServerConn getServer_conn() {
    return server_conn;
  }

  public void setServer_conn(ServerConn server_conn) {
    this.server_conn = server_conn;
  }

  public Request getRequest() {
    return request;
  }

  public void setRequest(Request request) {
    this.request = request;
  }

  public Response getResponse() {
    return response;
  }

  public void setResponse(Response response) {
    this.response = response;
  }

  public static long getSerialversionuid() {
    return serialVersionUID;
  }
}
