package com.beamvex.cattrack.redis.model;

import java.util.ArrayList;

public class Request {
	private String method;
	private String scheme;
	private String host;
	private int port;
	private String path;
	private String http_version;
	private ArrayList<ArrayList<String>> headers;
	private int contentLength;
	private String contentHash;
	private double timestamp_start;
	private double timestamp_end;
	private String pretty_host;

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getScheme() {
		return scheme;
	}

	public void setScheme(String scheme) {
		this.scheme = scheme;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public int getPort() {
		return port;
	}

	public void setPort(int port) {
		this.port = port;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getHttp_version() {
		return http_version;
	}

	public void setHttp_version(String http_version) {
		this.http_version = http_version;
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

	public String getPretty_host() {
		return pretty_host;
	}

	public void setPretty_host(String pretty_host) {
		this.pretty_host = pretty_host;
	}
}