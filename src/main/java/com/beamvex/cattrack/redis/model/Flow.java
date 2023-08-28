package com.beamvex.cattrack.redis.model;

import java.io.Serializable;

import org.springframework.data.redis.core.RedisHash;

@RedisHash(value = "Flow", timeToLive = 86400L)
public class Flow implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7512773021726870850L;

	private String id;
	private String data;
	private String body;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
