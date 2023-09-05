package com.beamvex.cattrack.scheduler;

import java.util.Map;
import javax.sql.DataSource;
import org.quartz.JobDetail;
import org.quartz.SimpleTrigger;
import org.quartz.Trigger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.autoconfigure.quartz.QuartzDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.quartz.JobDetailFactoryBean;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.scheduling.quartz.SimpleTriggerFactoryBean;
import org.springframework.scheduling.quartz.SpringBeanJobFactory;
import jakarta.annotation.PostConstruct;

@Configuration
@EnableAutoConfiguration
@ConditionalOnExpression("'${using.spring.schedulerFactory}'=='true'")
public class SpringQrtzScheduler {

  Logger logger = LoggerFactory.getLogger(getClass());

  @Autowired private ApplicationContext applicationContext;

  @PostConstruct
  public void init() {
    logger.info("Hello world from Spring...");
  }

  @Bean
  public SpringBeanJobFactory springBeanJobFactory() {
    SpringBeanJobFactory jobFactory = new SpringBeanJobFactory();
    logger.debug("Configuring Job factory");

    jobFactory.setApplicationContext(applicationContext);
    return jobFactory;
  }

  @Bean
  public SchedulerFactoryBean scheduler(
      Map<String, JobDetail> jobMap, Map<String, Trigger> triggers, DataSource quartzDataSource) {

    SchedulerFactoryBean schedulerFactory = new SchedulerFactoryBean();
    schedulerFactory.setConfigLocation(new ClassPathResource("quartz.properties"));

    logger.debug("Setting the Scheduler up");
    schedulerFactory.setJobFactory(springBeanJobFactory());

    JobDetail[] jobs = jobMap.values().toArray(new JobDetail[0]);
    Trigger[] tr = triggers.values().toArray(new Trigger[0]);
    schedulerFactory.setJobDetails(jobs);
    schedulerFactory.setTriggers(tr);

    // Comment the following line to use the default Quartz job store.
    schedulerFactory.setDataSource(quartzDataSource);

    return schedulerFactory;
  }

  @Bean(name = "FetchJob")
  public JobDetailFactoryBean jobDetailFetchJob() {

    JobDetailFactoryBean jobDetailFactory = new JobDetailFactoryBean();
    jobDetailFactory.setJobClass(SampleJob.class);
    jobDetailFactory.setName("Qrtz_Job_Detail_Fetch");
    jobDetailFactory.setDescription("Invoke Sample Job service...");
    jobDetailFactory.setDurability(true);
    return jobDetailFactory;
  }

  @Bean(name = "FetchTrigger")
  public SimpleTriggerFactoryBean triggerFetchJob(@Qualifier("FetchJob") JobDetail job) {

    SimpleTriggerFactoryBean trigger = new SimpleTriggerFactoryBean();
    trigger.setJobDetail(job);

    int frequencyInSec = 10;
    logger.info("Configuring trigger to fire every {} seconds", frequencyInSec);

    trigger.setRepeatInterval(frequencyInSec * 1000);
    trigger.setRepeatCount(SimpleTrigger.REPEAT_INDEFINITELY);
    trigger.setName("Qrtz_Trigger_Fetch");

    return trigger;
  }

  @Bean(name = "HousekeepingJob")
  public JobDetailFactoryBean jobDetailHousekeepingJob() {

    JobDetailFactoryBean jobDetailFactory = new JobDetailFactoryBean();
    jobDetailFactory.setJobClass(HousekeepingJob.class);
    jobDetailFactory.setName("Qrtz_Job_Detail_Housekeeping");
    jobDetailFactory.setDescription("Invoke Sample Job service...");
    jobDetailFactory.setDurability(true);
    return jobDetailFactory;
  }

  @Bean(name = "HousekeepingTrigger")
  public SimpleTriggerFactoryBean triggerHousekeepingJob(
      @Qualifier("HousekeepingJob") JobDetail job) {

    SimpleTriggerFactoryBean trigger = new SimpleTriggerFactoryBean();
    trigger.setJobDetail(job);

    int frequencyInSec = 10;
    logger.info("Configuring trigger to fire every {} seconds", frequencyInSec);

    trigger.setRepeatInterval(frequencyInSec * 1000);
    trigger.setRepeatCount(SimpleTrigger.REPEAT_INDEFINITELY);
    trigger.setName("Qrtz_Trigger_Housekeeping");

    return trigger;
  }

  @Bean
  @QuartzDataSource
  @ConfigurationProperties(prefix = "spring.datasource")
  public DataSource quartzDataSource() {
    return DataSourceBuilder.create().build();
  }
}
