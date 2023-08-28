package com.beamvex.cattrack.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.beamvex.cattrack.redis.FlowRepository;
import com.beamvex.cattrack.redis.model.Flow;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

@Service
public class TranformFlowList {

	@Autowired
	FlowRepository flowRepository;

	Logger logger = LoggerFactory.getLogger(getClass());

	public void transformFlows(String flows) throws JsonMappingException, JsonProcessingException {

		ObjectMapper mapper = new ObjectMapper();

		mapper.findAndRegisterModules();

		Flow flowList[] = mapper.readValue(flows, Flow[].class);

		ObjectWriter prettier = mapper.writerWithDefaultPrettyPrinter();

		for (Flow flowObj : flowList) {

			String flowData = prettier.writeValueAsString(flowObj);
			String id = flowObj.getId();

			logger.debug(flowData);
			logger.info("Saving {}", id);

			flowRepository.save(flowObj);

			break;

		}
	}

}
