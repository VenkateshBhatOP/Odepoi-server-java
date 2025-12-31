package com.odepoi.server.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "trips")
public class Trip {
    @Id
    private String id;

    @org.springframework.data.mongodb.core.mapping.Field("owner")
    private String ownerId;

    // @DBRef
    // private User owner;

    private String title;
    private String coverUrl;

    private List<Waypoint> waypoints;

    private Date startDate;
    private Date endDate;
    private String visibility; // public, private, invite
    private String difficulty; // easy, intermediate, hard
    private Integer likeCount = 0;

    private Date createdAt;
    private Date updatedAt;

    @Data
    public static class Waypoint {
        private String name;
        private Double lat;
        private Double lng;
        private Boolean stopover;
    }
}
