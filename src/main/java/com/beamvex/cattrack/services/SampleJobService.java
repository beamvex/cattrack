package com.beamvex.cattrack.services;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.concurrent.atomic.AtomicInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SampleJobService {

    public static final long EXECUTION_TIME = 5000L;

    private Logger logger = LoggerFactory.getLogger(getClass());

    private AtomicInteger count = new AtomicInteger();

    public void executeSampleJob() {

        logger.info("The sample job has begun...");
        try {
            
        	HttpRequest request = HttpRequest.newBuilder()
        			  .uri(new URI("https://postman-echo.com/get"))
        			  .header("key1", "value1")
        			  .header("key2", "value2")
        			  .GET()
        			  .build();
        
        	HttpClient client = HttpClient.newHttpClient();
        	
        	HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
        	
        	logger.info(request.toString());
        	logger.info(response.body());
            
        } catch (URISyntaxException e) {
        	logger.error("Error while executing sample job", e);
		} catch (IOException e) {
			logger.error("Error while executing sample job", e);
		} catch (InterruptedException e) {
			logger.error("Error while executing sample job", e);
		} finally {
            count.incrementAndGet();
            logger.info("Sample job has finished...");
        }
    }

    public int getNumberOfInvocations() {
        return count.get();
    }
}