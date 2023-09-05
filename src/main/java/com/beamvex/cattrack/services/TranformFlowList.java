package com.beamvex.cattrack.services;

import java.util.Date;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.beamvex.cattrack.redis.model.Flow;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

@Service
public class TranformFlowList {

  @Autowired DeleteFlowJobService deleteService;

  @Autowired GetCatTrackDataService getCatTrackDataService;

  @Value("${filterHost}")
  private String filterHost;

  Logger logger = LoggerFactory.getLogger(getClass());

  public void transformFlows(String flows, String xsrfToken)
      throws JsonMappingException, JsonProcessingException {

    ObjectMapper mapper = new ObjectMapper();

    mapper.findAndRegisterModules();

    Flow flowList[] = mapper.readValue(flows, Flow[].class);

    ObjectWriter prettier = mapper.writerWithDefaultPrettyPrinter();

    for (Flow flowObj : flowList) {

      String flowData = prettier.writeValueAsString(flowObj);
      String id = flowObj.getId();

      String host = flowObj.getRequest().getPretty_host();

      if (StringUtils.equals(host, filterHost)) {

        Long epoch;
        if (flowObj.getResponse() != null) {

          epoch = (long) flowObj.getResponse().getTimestamp_end();
        } else if (flowObj.getRequest() != null) {
          epoch = (long) flowObj.getRequest().getTimestamp_start();
        } else {
          epoch = 1l;
        }

        Date epochDate = new Date(epoch * 1000);
        Date now = new Date();
        Long age = now.getTime() - epochDate.getTime();

        String date = new java.text.SimpleDateFormat("MM/dd/yyyy HH:mm:ss").format(epochDate);

        logger.debug("Flow time: {} {} ago", date, age);

        logger.debug(flowData);
        logger.debug("Saving {}", id);

        getCatTrackDataService.getCatData(id, xsrfToken);

        if (age > 2 * 60 * 1000) {
          deleteService.deleteFlow(id, xsrfToken);
        }

      } else {
        logger.debug("Deleting filterHost {} {}", id, host);
        deleteService.deleteFlow(id, xsrfToken);
      }
    }
  }
}
