package com.beamvex.cattrack.services;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.text.StringSubstitutor;
import org.apache.http.client.utils.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.beamvex.cattrack.elastic.CatTrackRepository;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class GetCatTrackDataService {

  private Logger logger = LoggerFactory.getLogger(getClass());

  @Autowired CatTrackRepository catTrackRepository;

  @Value("${mitmHost}")
  private String mitmHost;

  @Value("${mitmProtocol}")
  private String mitmProtocol;

  @Value("${mitmPort}")
  private Integer mitmPort;

  @Value("${mitmResponseContent}")
  private String mitmResponseContent;

  public void getCatData(String flowId, String xsrfToken) {

    try {

      Map<String, String> attrs = new HashMap<>();
      attrs.put("id", flowId);
      attrs.put("xsrf", xsrfToken);
      StringSubstitutor sub = new StringSubstitutor(attrs);

      URIBuilder uriBuilder = new URIBuilder();
      uriBuilder.setHost(mitmHost);
      uriBuilder.setPort(mitmPort);
      uriBuilder.setScheme(mitmProtocol);
      uriBuilder.addParameter("lines", "513");
      uriBuilder.setPath(sub.replace(mitmResponseContent));
      URL url = uriBuilder.build().toURL();

      HttpRequest request =
          HttpRequest.newBuilder()
              .uri(url.toURI())
              .header("cookie", sub.replace("_xsrf=${xsrf}"))
              .GET()
              .build();

      HttpClient client = HttpClient.newHttpClient();

      HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

      logger.debug(request.toString());
      String body = response.body();

      ObjectMapper mapper = new ObjectMapper();

      mapper.findAndRegisterModules();

      StringBuilder jsonStrBldr = new StringBuilder();

      Map<String, Object> data = mapper.readValue(body, Map.class);

      ArrayList<Object> lines = (ArrayList<Object>) data.get("lines");

      for (Object line : lines) {
        ArrayList<Object> parts = (ArrayList<Object>) line;

        for (Object part : parts) {
          ArrayList<Object> bits = (ArrayList<Object>) part;
          jsonStrBldr.append(bits.get(1));
        }
      }
      String jsonStr = jsonStrBldr.toString();
      CatTrackResponse cattrack = mapper.readValue(jsonStr, CatTrackResponse.class);

      if (cattrack.getData() != null && cattrack.getData().length > 0) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
        ZonedDateTime zonedDateTime =
            ZonedDateTime.parse(cattrack.getData()[0].getPositiondate() + " Z", formatter);

        logger.debug(
            "{} {} {}",
            new Date(cattrack.getData()[0].getTimep()),
            cattrack.getData()[0].getPositiondate(),
            zonedDateTime);

        cattrack.getData()[0].setTimep(zonedDateTime.toInstant().toEpochMilli());

        StringBuilder sb = new StringBuilder();
        sb.append(cattrack.getData()[0].getDid())
            .append("_")
            .append(cattrack.getData()[0].getTimep());

        cattrack.setId(sb.toString());

        catTrackRepository.save(cattrack);
      }
      // logger.info();
      // ObjectWriter prettier = mapper.writerWithDefaultPrettyPrinter();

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
