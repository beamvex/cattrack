package com.beamvex.cattrack.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DatabaseHousekeepingService {

  private Logger logger = LoggerFactory.getLogger(getClass());

  public DatabaseHousekeepingService() {
    logger.info("STARTING DB SERVICE");
  }

  public void housekeepingJob() {}
}
