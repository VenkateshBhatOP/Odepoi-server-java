package com.odepoi.server.repository;

import com.odepoi.server.model.Trip;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TripRepository extends MongoRepository<Trip, String> {
    List<Trip> findByVisibility(String visibility);
}
