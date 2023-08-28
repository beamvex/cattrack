package com.beamvex.cattrack.redis;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.beamvex.cattrack.redis.model.Flow;

@Repository
public interface FlowRepository extends CrudRepository<Flow, String> {

}
