package com.beamvex.cattrack.elastic;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;

@Service
public class CatTrackRepository {

  Logger logger = LoggerFactory.getLogger(getClass());

  private Map<String, CatTrackResponse> responseCache = new HashMap<String, CatTrackResponse>();

  @Value("${datadir}")
  private String datadir;

  private File dir;

  private ObjectMapper om;

  @PostConstruct
  public void init() {
    logger.info("Starting Data Repo...");

    om = new ObjectMapper();
    om.findAndRegisterModules();

    dir = new File(datadir);

    dir.mkdirs();

    File[] dataFiles = dir.listFiles();

    for (File dataFile : dataFiles) {
      String dataStr = null;
      try {
        dataStr = FileUtils.readFileToString(dataFile, StandardCharsets.UTF_8);
      } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      }
      CatTrackResponse response = null;
      try {
        response = om.readValue(dataStr, CatTrackResponse.class);
      } catch (JsonProcessingException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      }
      responseCache.put(response.getId(), response);
    }
  }

  public List<CatTrackResponse> findByTimestamp(Long timestamp) {
    List<CatTrackResponse> result = new ArrayList<CatTrackResponse>();

    for (Entry<String, CatTrackResponse> entry : responseCache.entrySet()) {
      CatTrackResponse response = entry.getValue();
      if (response.getData()[0].getTimep() < timestamp) {
        result.add(response);
      }
    }

    return result;
  }

  public List<CatTrackResponse> findByCat(Long cat) {

    List<CatTrackResponse> result = new ArrayList<CatTrackResponse>();

    for (Entry<String, CatTrackResponse> entry : responseCache.entrySet()) {
      CatTrackResponse response = entry.getValue();
      if (response.getData()[0].getDid().equals(String.valueOf(cat))) {
        result.add(response);
      }
    }

    result.sort(
        (CatTrackResponse o1, CatTrackResponse o2) -> {
          Long t1 = o1.getData()[0].getTimep();
          Long t2 = o2.getData()[0].getTimep();

          return t2.compareTo(t1);
        });

    return result;
  }

  public void save(CatTrackResponse response) {

    responseCache.put(response.getId(), response);

    File saveData = new File(dir, response.getId());

    try {
      FileUtils.write(saveData, om.writeValueAsString(response), StandardCharsets.UTF_8);
    } catch (IOException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
  }

  public void delete(CatTrackResponse response) {

    responseCache.remove(response.getId());

    File deleteData = new File(dir, response.getId());

    deleteData.delete();
  }
}
