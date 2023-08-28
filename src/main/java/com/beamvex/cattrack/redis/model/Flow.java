package com.beamvex.cattrack.redis.model;

import java.io.Serializable;
import java.util.ArrayList;

import org.springframework.data.redis.core.RedisHash;

@RedisHash(value = "Flow", timeToLive = 86400L)
public class Flow implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7512773021726870850L;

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

	public class ClientConn {
		private String id;
		private ArrayList<Object> peername;
		private ArrayList<Object> sockname;
		private boolean tls_established;
		private Object cert;
		private String sni;
		private String cipher;
		private String alpn;
		private String tls_version;
		private double timestamp_start;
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

		public boolean isTls_established() {
			return tls_established;
		}

		public void setTls_established(boolean tls_established) {
			this.tls_established = tls_established;
		}

		public Object getCert() {
			return cert;
		}

		public void setCert(Object cert) {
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

	private String id;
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
