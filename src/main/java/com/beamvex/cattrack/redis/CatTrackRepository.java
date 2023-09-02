package com.beamvex.cattrack.redis;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.beamvex.cattrack.redis.model.ubeequee.CatTrackResponse;

@Repository
public interface CatTrackRepository extends CrudRepository<CatTrackResponse, String> {}
