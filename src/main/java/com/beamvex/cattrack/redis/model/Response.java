package com.beamvex.cattrack.redis.model;

import java.util.ArrayList;

public class Response {
	private String http_version;
	private int status_code;
	private String reason;
	private ArrayList<ArrayList<String>> headers;
	private int contentLength;
	private String contentHash;
	private double timestamp_start;
	private double timestamp_end;

	public String getHttp_version() {
		return http_version;
	}

	public void setHttp_version(String http_version) {
		this.http_version = http_version;
	}

	public int getStatus_code() {
		return status_code;
	}

	public void setStatus_code(int status_code) {
		this.status_code = status_code;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public ArrayList<ArrayList<String>> getHeaders() {
		return headers;
	}

	public void setHeaders(ArrayList<ArrayList<String>> headers) {
		this.headers = headers;
	}

	public int getContentLength() {
		return contentLength;
	}

	public void setContentLength(int contentLength) {
		this.contentLength = contentLength;
	}

	public String getContentHash() {
		return contentHash;
	}

	public void setContentHash(String contentHash) {
		this.contentHash = contentHash;
	}

	public double getTimestamp_start() {
		return timestamp_start;
	}

	public void setTimestamp_start(double timestamp_start) {
		this.timestamp_start = timestamp_start;
	}

	public double getTimestamp_end() {
		return timestamp_end;
	}

	public void setTimestamp_end(double timestamp_end) {
		this.timestamp_end = timestamp_end;
	}

}