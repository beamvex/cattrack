package com.beamvex.cattrack.elastic;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;

@Repository
public interface CatTrackRepository extends ElasticsearchRepository<CatTrackResponse, String> {}
