package com.beamvex.cattrack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.beamvex.cattrack.config.CatTrackConfig;
import com.beamvex.cattrack.elastic.CatTrackRepository;
import com.beamvex.cattrack.redis.model.cats.Cat;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;

@RestController
public class CatController {

  @Autowired CatTrackConfig cats;

  @Autowired CatTrackRepository catTrackRepository;

  @GetMapping("/cat")
  public Map<String, Cat> cats() {
    return cats.getCats();
  }

  @GetMapping("/cat/{id}")
  public Cat cat(@PathVariable(value = "id") String catId) {
    return cats.getCats().getOrDefault(catId, new Cat());
  }

  @GetMapping("/cat/{id}/response")
  public List<CatTrackResponse> catResponse(@PathVariable(value = "id") String catId) {
    Cat cat = cats.getCats().getOrDefault(catId, new Cat());

    if (cat.getId() != null) {
      List<Order> orders = new ArrayList<>();
      orders.add(new Sort.Order(Sort.Direction.DESC, "data.timep"));
      PageRequest page = PageRequest.of(0, 10, Sort.by(orders));

      Page<CatTrackResponse> responses = catTrackRepository.findByCat(cat.getId(), page);
      return responses.toList();
    }
    return null;
  }
}
