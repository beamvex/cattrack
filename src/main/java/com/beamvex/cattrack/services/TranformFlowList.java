package com.beamvex.cattrack.services;

import java.util.List;
import java.util.Map;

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

		List<Object> flowList = mapper.readValue(flows, List.class);

		ObjectWriter prettier = mapper.writerWithDefaultPrettyPrinter();

		for (Object flowObj : flowList) {

			Map<String, Object> flowMap = (Map<String, Object>) flowObj;

			String flowData = prettier.writeValueAsString(flowObj);
			String id = (String) flowMap.get("id");

			logger.debug(flowData);
			logger.info("Saving {}", id);

			Flow flow = new Flow();

			flow.setId(id);
			flow.setData(flowData);

			flowRepository.save(flow);

		}
	}

}
