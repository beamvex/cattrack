package com.beamvex.cattrack.redis.model.ubeequee;

public class Datum {
  private String battery;
  private int datatype;
  private String did;
  private String direction;
  private String eastwest;
  private String gpsrang;
  private int id;
  private int isbeidou;
  private double lat;
  private int lat_co;
  private double lng;
  private int lng_co;
  private String loc_floor;
  private String northsouth;
  private String positiondate;
  private String speed;
  private long timep;
  private TmpBase tmp_base[];
  private Object tmp_wifi[];
  private int mcc;
  private int mnc;

  public int getMnc() {
    return mnc;
  }

  public void setMnc(int mnc) {
    this.mnc = mnc;
  }

  public int getMcc() {
    return mcc;
  }

  public void setMcc(int mcc) {
    this.mcc = mcc;
  }

  public String getBattery() {
    return battery;
  }

  public void setBattery(String battery) {
    this.battery = battery;
  }

  public int getDatatype() {
    return datatype;
  }

  public void setDatatype(int datatype) {
    this.datatype = datatype;
  }

  public String getDid() {
    return did;
  }

  public void setDid(String did) {
    this.did = did;
  }

  public String getDirection() {
    return direction;
  }

  public void setDirection(String direction) {
    this.direction = direction;
  }

  public String getEastwest() {
    return eastwest;
  }

  public void setEastwest(String eastwest) {
    this.eastwest = eastwest;
  }

  public String getGpsrang() {
    return gpsrang;
  }

  public void setGpsrang(String gpsrang) {
    this.gpsrang = gpsrang;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public int getIsbeidou() {
    return isbeidou;
  }

  public void setIsbeidou(int isbeidou) {
    this.isbeidou = isbeidou;
  }

  public double getLat() {
    return lat;
  }

  public void setLat(double lat) {
    this.lat = lat;
  }

  public int getLat_co() {
    return lat_co;
  }

  public void setLat_co(int lat_co) {
    this.lat_co = lat_co;
  }

  public double getLng() {
    return lng;
  }

  public void setLng(double lng) {
    this.lng = lng;
  }

  public int getLng_co() {
    return lng_co;
  }

  public void setLng_co(int lng_co) {
    this.lng_co = lng_co;
  }

  public String getLoc_floor() {
    return loc_floor;
  }

  public void setLoc_floor(String loc_floor) {
    this.loc_floor = loc_floor;
  }

  public String getNorthsouth() {
    return northsouth;
  }

  public void setNorthsouth(String northsouth) {
    this.northsouth = northsouth;
  }

  public String getPositiondate() {
    return positiondate;
  }

  public void setPositiondate(String positiondate) {
    this.positiondate = positiondate;
  }

  public String getSpeed() {
    return speed;
  }

  public void setSpeed(String speed) {
    this.speed = speed;
  }

  public long getTimep() {
    return timep;
  }

  public void setTimep(long timep) {
    this.timep = timep;
  }

  public TmpBase[] getTmp_base() {
    return tmp_base;
  }

  public void setTmp_base(TmpBase[] tmp_base) {
    this.tmp_base = tmp_base;
  }

  public Object[] getTmp_wifi() {
    return tmp_wifi;
  }

  public void setTmp_wifi(Object[] tmp_wifi) {
    this.tmp_wifi = tmp_wifi;
  }
}
