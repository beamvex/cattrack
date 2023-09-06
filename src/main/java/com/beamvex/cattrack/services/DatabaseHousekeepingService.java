package com.beamvex.cattrack.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.beamvex.cattrack.elastic.CatTrackRepository;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;

@Service
public class DatabaseHousekeepingService {

  private Logger logger = LoggerFactory.getLogger(getClass());

  @Autowired CatTrackRepository catTrackRepository;

  public DatabaseHousekeepingService() {
    logger.info("STARTING DB SERVICE");
  }

  public void housekeepingJob() {

    Pageable pageable = null;

    long now = System.currentTimeMillis();

    now -= 86400000l;
    now *= 100l;

    logger.info("Request older than {}", now);

    Page<CatTrackResponse> result = catTrackRepository.findByTimestamp(now, pageable);

    logger.info("{}", result.getSize());
  }
}
