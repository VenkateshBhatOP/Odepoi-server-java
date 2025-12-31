package com.odepoi.server.controller;

import com.odepoi.server.model.User;
import com.odepoi.server.model.Trip;
import com.odepoi.server.repository.TripRepository;
import com.odepoi.server.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Sort;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1/trips")
@CrossOrigin(origins = "*") // For development flexibility
public class TripController {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Trip> listTrips(@RequestParam(name = "sort", required = false) String sort) {
        if ("popular".equals(sort)) {
            return tripRepository.findAll(Sort.by(Sort.Direction.DESC, "likeCount"));
        } else if ("upcoming".equals(sort)) {
            // User requested: "trips that are added by the users in desending order of the
            // created date"
            return tripRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
        }
        // Default / Newest
        return tripRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    @PostMapping
    public ResponseEntity<?> createTrip(@RequestBody Trip trip) {
        // NOTE: Auth info collection typically happens via SecurityContext
        // For parallel comparison, we are currently bypassing full auth in Java
        // We will assign a hardcoded user or first found user for now to make it work

        if (trip.getOwnerId() == null) {
            // Temporary: Assign to first user created (the test user) if no owner provided
            // In production, this comes from the JWT token
            userRepository.findAll().stream().findFirst().ifPresent(u -> trip.setOwnerId(u.getId()));
        }

        trip.setCreatedAt(new Date());
        trip.setUpdatedAt(new Date());

        Trip savedTrip = tripRepository.save(trip);
        return ResponseEntity.status(201).body(savedTrip);
    }
}
