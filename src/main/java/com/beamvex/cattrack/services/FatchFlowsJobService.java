package com.beamvex.cattrack.services;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

import org.apache.http.client.utils.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FatchFlowsJobService {

	private Logger logger = LoggerFactory.getLogger(getClass());

	@Value("${mitmHost}")
	private String mitmHost;

	@Value("${mitmProtocol}")
	private String mitmProtocol;

	@Value("${mitmFlowsPath}")
	private String mitmFlowsPath;

	@Value("${mitmPort}")
	private Integer mitmPort;

	@Autowired
	private TranformFlowList transformFlowList;

	public void executeSampleJob() {

		logger.info("The sample job has begun...");
		try {

			URIBuilder uriBuilder = new URIBuilder();
			uriBuilder.setHost(mitmHost);
			uriBuilder.setPort(mitmPort);
			uriBuilder.setScheme(mitmProtocol);
			uriBuilder.setPath(mitmFlowsPath);
			uriBuilder.addParameter("topic", "java");
			uriBuilder.addParameter("version", "8");
			URL url = uriBuilder.build().toURL();

			HttpRequest request = HttpRequest.newBuilder().uri(url.toURI()).GET().build();

			HttpClient client = HttpClient.newHttpClient();

			HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

			logger.info(request.toString());

			transformFlowList.transformFlows(response.body());

		} catch (URISyntaxException e) {
			logger.error("Error while executing sample job", e);
		} catch (IOException e) {
			logger.error("Error while executing sample job", e);
		} catch (InterruptedException e) {
			logger.error("Error while executing sample job", e);
		} finally {
			logger.info("Sample job has finished...");
		}
	}

}