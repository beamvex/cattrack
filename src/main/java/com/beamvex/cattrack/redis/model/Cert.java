package com.beamvex.cattrack.redis.model;

public class Cert {
	private Object keyinfo[];
	private String sha256;
	private int notbefore;
	private int notafter;
	private String serial;
	private String subject[][];
	private String issuer[][];
	private String altnames[];

	public Object[] getKeyinfo() {
		return keyinfo;
	}

	public void setKeyinfo(Object keyinfo[]) {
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

	public String[][] getSubject() {
		return subject;
	}

	public void setSubject(String[][] subject) {
		this.subject = subject;
	}

	public String[][] getIssuer() {
		return issuer;
	}

	public void setIssuer(String[][] issuer) {
		this.issuer = issuer;
	}

	public String[] getAltnames() {
		return altnames;
	}

	public void setAltnames(String[] altnames) {
		this.altnames = altnames;
	}
}