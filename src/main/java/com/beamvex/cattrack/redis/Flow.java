package com.beamvex.cattrack.redis;

import java.io.Serializable;

import org.springframework.data.redis.core.RedisHash;

@RedisHash("Flow")
public class Flow implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7512773021726870850L;

	private String id;
	private String data;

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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
