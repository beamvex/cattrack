package com.beamvex.cattrack.elastic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;

@Repository
public interface CatTrackRepository extends ElasticsearchRepository<CatTrackResponse, String> {

  @Query("{\"bool\": {\"must\": [{\"range\": {\"data.timep\": { \"gte\" : 10, \"lte\" : ?0 }}}]}}")
  Page<CatTrackResponse> findByTimestamp(Long timestamp, Pageable pageable);

  @Query("{\"bool\": {\"must\": [{\"match\": {\"data.did\": \"?0\"}}]}}")
  Page<CatTrackResponse> findByCat(Long timestamp, Pageable pageable);
}
