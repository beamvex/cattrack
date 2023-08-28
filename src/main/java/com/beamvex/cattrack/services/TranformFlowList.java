package com.beamvex.cattrack.services;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

@Service
public class TranformFlowList {

	Logger logger = LoggerFactory.getLogger(getClass());

	public void transformFlows(String flows) throws JsonMappingException, JsonProcessingException {

		ObjectMapper mapper = new ObjectMapper();

		mapper.findAndRegisterModules();

		List<Object> flowMap = mapper.readValue(flows, List.class);

		ObjectWriter prettier = mapper.writerWithDefaultPrettyPrinter();

		for (Object flow : flowMap) {

			logger.info(prettier.writeValueAsString(flow));
		}
	}

}
