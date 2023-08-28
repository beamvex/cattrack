package com.beamvex.cattrack.redis.model;

import java.util.ArrayList;

public class ServerConn {
	private String id;
	private ArrayList<Object> peername;
	private ArrayList<Object> sockname;
	private ArrayList<Object> address;
	private boolean tls_established;
	private Cert cert;
	private String sni;
	private String cipher;
	private String alpn;
	private String tls_version;
	private double timestamp_start;
	private double timestamp_tcp_setup;
	private double timestamp_tls_setup;
	private double timestamp_end;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public ArrayList<Object> getPeername() {
		return peername;
	}

	public void setPeername(ArrayList<Object> peername) {
		this.peername = peername;
	}

	public ArrayList<Object> getSockname() {
		return sockname;
	}

	public void setSockname(ArrayList<Object> sockname) {
		this.sockname = sockname;
	}

	public ArrayList<Object> getAddress() {
		return address;
	}

	public void setAddress(ArrayList<Object> address) {
		this.address = address;
	}

	public boolean isTls_established() {
		return tls_established;
	}

	public void setTls_established(boolean tls_established) {
		this.tls_established = tls_established;
	}

	public Cert getCert() {
		return cert;
	}

	public void setCert(Cert cert) {
		this.cert = cert;
	}

	public String getSni() {
		return sni;
	}

	public void setSni(String sni) {
		this.sni = sni;
	}

	public String getCipher() {
		return cipher;
	}

	public void setCipher(String cipher) {
		this.cipher = cipher;
	}

	public String getAlpn() {
		return alpn;
	}

	public void setAlpn(String alpn) {
		this.alpn = alpn;
	}

	public String getTls_version() {
		return tls_version;
	}

	public void setTls_version(String tls_version) {
		this.tls_version = tls_version;
	}

	public double getTimestamp_start() {
		return timestamp_start;
	}

	public void setTimestamp_start(double timestamp_start) {
		this.timestamp_start = timestamp_start;
	}

	public double getTimestamp_tcp_setup() {
		return timestamp_tcp_setup;
	}

	public void setTimestamp_tcp_setup(double timestamp_tcp_setup) {
		this.timestamp_tcp_setup = timestamp_tcp_setup;
	}

	public double getTimestamp_tls_setup() {
		return timestamp_tls_setup;
	}

	public void setTimestamp_tls_setup(double timestamp_tls_setup) {
		this.timestamp_tls_setup = timestamp_tls_setup;
	}

	public double getTimestamp_end() {
		return timestamp_end;
	}

	public void setTimestamp_end(double timestamp_end) {
		this.timestamp_end = timestamp_end;
	}

}