package com.beamvex.cattrack.elastic;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;
import com.beamvex.cattrack.redis.model.Flow;

@Repository
public interface FlowRepository extends ElasticsearchRepository<Flow, String> {}
