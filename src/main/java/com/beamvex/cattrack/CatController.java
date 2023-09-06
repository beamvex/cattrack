package com.beamvex.cattrack;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.beamvex.cattrack.config.Cat;
import com.beamvex.cattrack.config.CatTrackConfig;

@RestController
public class CatController {

  @Autowired CatTrackConfig cats;

  @GetMapping("/cat")
  public Map<String, Cat> cats() {
    return cats.getCats();
  }

  @GetMapping("/cat/{id}")
  public Cat cat(@PathVariable(value = "id") String catId) {
    return cats.getCats().getOrDefault(catId, new Cat());
  }
}
