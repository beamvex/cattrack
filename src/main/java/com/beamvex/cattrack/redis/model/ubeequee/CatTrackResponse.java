package com.beamvex.cattrack.redis.model.ubeequee;

import java.util.ArrayList;

public class CatTrackResponse {

	// import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
	// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
	/*
	 * ObjectMapper om = new ObjectMapper(); Root root = om.readValue(myJsonString,
	 * Root.class);
	 */
	public class Datum {
		public String battery;
		public int datatype;
		public String did;
		public String direction;
		public String eastwest;
		public String gpsrang;
		public int id;
		public int isbeidou;
		public double lat;
		public int lat_co;
		public double lng;
		public int lng_co;
		public String loc_floor;
		public String northsouth;
		public String positiondate;
		public String speed;
		public long timep;
		public ArrayList<TmpBase> tmp_base;
		public ArrayList<Object> tmp_wifi;
	}

	public class Root {
		public ArrayList<Datum> data;
		public String message;
		public int status;
	}

	public class TmpBase {
		public String cid;
		public String lac;
		public String rxlev;
	}

}
