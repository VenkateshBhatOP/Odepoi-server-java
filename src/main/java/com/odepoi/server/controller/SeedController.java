package com.odepoi.server.controller;

import com.odepoi.server.model.Post;
import com.odepoi.server.model.Trip;
import com.odepoi.server.model.User;
import com.odepoi.server.repository.PostRepository;
import com.odepoi.server.repository.TripRepository;
import com.odepoi.server.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/seed")
@CrossOrigin(origins = "*")
public class SeedController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private PostRepository postRepository;

    @PostMapping
    public ResponseEntity<String> seedDatabase() {
        // 1. Clear existing data
        postRepository.deleteAll();
        tripRepository.deleteAll();
        userRepository.deleteAll();

        // 2. Create 5 Users
        List<User> users = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            User user = new User();
            user.setUsername("User" + i);
            user.setEmail("user" + i + "@example.com");
            user.setAvatarUrl("https://i.pravatar.cc/150?u=" + i);
            user.setBio("Bio for User " + i);
            user.setProvider("local");
            user.setProviderId("local_user_" + i);
            users.add(userRepository.save(user));
        }

        Random random = new Random();
        List<String> difficulties = Arrays.asList("Easy", "Intermediate", "Hard");

        // 3. Create Trips (2-3 per user)
        List<Trip> trips = new ArrayList<>();
        for (User user : users) {
            int numTrips = random.nextInt(2) + 1; // 1 to 2 trips
            for (int j = 0; j < numTrips; j++) {
                Trip trip = new Trip();
                trip.setOwnerId(user.getId());
                trip.setTitle(user.getUsername() + "'s Adventure " + (j + 1));
                trip.setDifficulty(difficulties.get(random.nextInt(difficulties.size())));
                trip.setVisibility("public");
                trip.setLikeCount(random.nextInt(50)); // Random likes 0-50

                // Random dates
                Calendar cal = Calendar.getInstance();
                cal.add(Calendar.DAY_OF_YEAR, random.nextInt(30));
                trip.setStartDate(cal.getTime());
                cal.add(Calendar.DAY_OF_YEAR, 5);
                trip.setEndDate(cal.getTime());
                trip.setCreatedAt(new Date());
                trip.setUpdatedAt(new Date());

                // Dummy Waypoints
                List<Trip.Waypoint> waypoints = new ArrayList<>();
                Trip.Waypoint wp1 = new Trip.Waypoint();
                wp1.setName("Start Point");
                wp1.setLat(12.9716);
                wp1.setLng(77.5946);
                waypoints.add(wp1);
                trip.setWaypoints(waypoints);

                trips.add(tripRepository.save(trip));
            }
        }

        // 4. Create Posts (2-3 per user)
        for (User user : users) {
            int numPosts = random.nextInt(3) + 1;
            for (int k = 0; k < numPosts; k++) {
                Post post = new Post();
                post.setAuthorId(user.getId());
                post.setText("Check out this amazing place! #" + (k + 1));
                post.setLikeCount(random.nextInt(100)); // Random likes
                post.setCreatedAt(new Date());
                post.setUpdatedAt(new Date());

                // Optionally link to a random trip
                if (!trips.isEmpty() && random.nextBoolean()) {
                    post.setTripId(trips.get(random.nextInt(trips.size())).getId());
                }

                postRepository.save(post);
            }
        }

        return ResponseEntity.ok("Database seeded with 5 users (" + users.size() + " created), " + trips.size()
                + " trips, and sample posts.");
    }
}
