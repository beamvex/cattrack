package com.beamvex.cattrack.elastic;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;

@Service
public class CatTrackRepository {

  Logger logger = LoggerFactory.getLogger(getClass());

  @Value("${datadir}")
  private String datadir;

  private File dir;

  @PostConstruct
  public void init() {
    logger.info("Starting Data Repo...");

    dir = new File(datadir);

    dir.mkdirs();
  }

  public List<CatTrackResponse> findByTimestamp(Long timestamp) {
    return new ArrayList<CatTrackResponse>();
  }

  public List<CatTrackResponse> findByCat(Long cat) {
    return new ArrayList<CatTrackResponse>();
  }

  public void save(CatTrackResponse cattrack) {
    ObjectMapper om = new ObjectMapper();
    om.findAndRegisterModules();

    File saveData = new File(dir, cattrack.getId());

    try {
      FileUtils.write(saveData, om.writeValueAsString(cattrack), StandardCharsets.UTF_8);
    } catch (IOException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
  }
}
