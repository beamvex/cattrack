package com.beamvex.cattrack.scheduler;

import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.beamvex.cattrack.services.DatabaseHousekeepingService;

@Component
@DisallowConcurrentExecution
public class HousekeepingJob implements Job {

  Logger logger = LoggerFactory.getLogger(getClass());

  @Autowired private DatabaseHousekeepingService jobService;

  @Override
  public void execute(JobExecutionContext context) throws JobExecutionException {

    logger.info(
        "Job ** {} ** fired @ {}",
        context.getJobDetail().getKey().getName(),
        context.getFireTime());

    jobService.housekeepingJob();

    logger.info("Next job scheduled @ {}", context.getNextFireTime());
  }
}
