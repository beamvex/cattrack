package com.beamvex.cattrack.redis.model;

import java.util.ArrayList;

public class Cert {
	private ArrayList<Object> keyinfo;
	private String sha256;
	private int notbefore;
	private int notafter;
	private String serial;
	private ArrayList<ArrayList<String>> subject;
	private ArrayList<ArrayList<String>> issuer;
	private ArrayList<String> altnames;

	public ArrayList<Object> getKeyinfo() {
		return keyinfo;
	}

	public void setKeyinfo(ArrayList<Object> keyinfo) {
		this.keyinfo = keyinfo;
	}

	public String getSha256() {
		return sha256;
	}

	public void setSha256(String sha256) {
		this.sha256 = sha256;
	}

	public int getNotbefore() {
		return notbefore;
	}

	public void setNotbefore(int notbefore) {
		this.notbefore = notbefore;
	}

	public int getNotafter() {
		return notafter;
	}

	public void setNotafter(int notafter) {
		this.notafter = notafter;
	}

	public String getSerial() {
		return serial;
	}

	public void setSerial(String serial) {
		this.serial = serial;
	}

	public ArrayList<ArrayList<String>> getSubject() {
		return subject;
	}

	public void setSubject(ArrayList<ArrayList<String>> subject) {
		this.subject = subject;
	}

	public ArrayList<ArrayList<String>> getIssuer() {
		return issuer;
	}

	public void setIssuer(ArrayList<ArrayList<String>> issuer) {
		this.issuer = issuer;
	}

	public ArrayList<String> getAltnames() {
		return altnames;
	}

	public void setAltnames(ArrayList<String> altnames) {
		this.altnames = altnames;
	}
}