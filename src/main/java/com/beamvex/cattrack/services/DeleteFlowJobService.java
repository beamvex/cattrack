package com.beamvex.cattrack.services;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.text.StringSubstitutor;
import org.apache.http.client.utils.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DeleteFlowJobService {

  private Logger logger = LoggerFactory.getLogger(getClass());

  @Value("${mitmHost}")
  private String mitmHost;

  @Value("${mitmProtocol}")
  private String mitmProtocol;

  @Value("${mitmFlowDeletePath}")
  private String mitmFlowDeletePath;

  @Value("${mitmPort}")
  private Integer mitmPort;

  public void deleteFlow(String flowId, String xsrfToken) {

    try {

      Map<String, String> attrs = new HashMap<>();
      attrs.put("id", flowId);
      attrs.put("xsrf", xsrfToken);
      StringSubstitutor sub = new StringSubstitutor(attrs);

      URIBuilder uriBuilder = new URIBuilder();
      uriBuilder.setHost(mitmHost);
      uriBuilder.setPort(mitmPort);
      uriBuilder.setScheme(mitmProtocol);
      uriBuilder.setPath(sub.replace(mitmFlowDeletePath));
      URL url = uriBuilder.build().toURL();

      HttpRequest request =
          HttpRequest.newBuilder()
              .uri(url.toURI())
              .header("X-XSRFToken", xsrfToken)
              .header("cookie", sub.replace("_xsrf=${xsrf}"))
              .DELETE()
              .build();

      HttpClient client = HttpClient.newHttpClient();

      HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

      logger.debug(request.toString());
      logger.debug(response.body());

    } catch (URISyntaxException e) {
      logger.error("Error while executing sample job", e);
    } catch (IOException e) {
      logger.error("Error while executing sample job", e);
    } catch (InterruptedException e) {
      logger.error("Error while executing sample job", e);
    } finally {
      logger.debug("Sample job has finished...");
    }
  }
}
