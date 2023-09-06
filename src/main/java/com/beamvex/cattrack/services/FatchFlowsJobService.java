package com.beamvex.cattrack.services;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.text.StringSubstitutor;
import org.apache.http.client.utils.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.beamvex.cattrack.config.CatTrackConfig;

@Service
public class FatchFlowsJobService {

  private Logger logger = LoggerFactory.getLogger(getClass());

  @Value("${mitmHost}")
  private String mitmHost;

  @Value("${mitmProtocol}")
  private String mitmProtocol;

  @Value("${mitmRootPath}")
  private String mitmRootPath;

  @Value("${mitmFlowsPath}")
  private String mitmFlowsPath;

  @Value("${mitmPort}")
  private Integer mitmPort;

  @Autowired private CatTrackConfig cats;

  Pattern p = Pattern.compile("_xsrf=([^;]+); Path=/");

  @Autowired private TranformFlowList transformFlowList;

  public String getXSRFToken() throws URISyntaxException, IOException, InterruptedException {
    URIBuilder uriBuilder = new URIBuilder();
    uriBuilder.setHost(mitmHost);
    uriBuilder.setPort(mitmPort);
    uriBuilder.setScheme(mitmProtocol);
    uriBuilder.setPath(mitmRootPath);
    URL url = uriBuilder.build().toURL();

    HttpRequest request = HttpRequest.newBuilder().uri(url.toURI()).GET().build();

    HttpClient client = HttpClient.newHttpClient();

    HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

    logger.debug(request.toString());

    List<String> setCookies = response.headers().allValues("set-cookie");

    for (String cookie : setCookies) {
      logger.debug(cookie);

      Matcher matches = p.matcher(cookie);
      if (matches.matches()) {
        logger.debug(matches.group(1));
        return matches.group(1);
      }
    }

    return null;
  }

  public void executeSampleJob() {

    boolean doNothing = false;

    if (doNothing) {

      logger.info("{}", cats.getCats());

      return;
    }

    logger.info("Fetch Data Job has begun...");
    try {

      String xsrfToken = getXSRFToken();

      Map<String, String> attrs = new HashMap<>();
      attrs.put("xsrf", xsrfToken);
      StringSubstitutor sub = new StringSubstitutor(attrs);

      URIBuilder uriBuilder = new URIBuilder();
      uriBuilder.setHost(mitmHost);
      uriBuilder.setPort(mitmPort);
      uriBuilder.setScheme(mitmProtocol);
      uriBuilder.setPath(mitmFlowsPath);
      URL url = uriBuilder.build().toURL();

      HttpRequest request =
          HttpRequest.newBuilder()
              .uri(url.toURI())
              .header("X-XSRFToken", xsrfToken)
              .header("cookie", sub.replace("_xsrf=${xsrf}"))
              .GET()
              .build();

      HttpClient client = HttpClient.newHttpClient();

      HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

      logger.debug(request.toString());

      transformFlowList.transformFlows(response.body(), xsrfToken);

    } catch (URISyntaxException e) {
      logger.error("Error while executing sample job", e);
    } catch (IOException e) {
      logger.error("Error while executing sample job", e);
    } catch (InterruptedException e) {
      logger.error("Error while executing sample job", e);
    } finally {
      logger.info("Fetch Data job has finished...");
    }
  }
}
