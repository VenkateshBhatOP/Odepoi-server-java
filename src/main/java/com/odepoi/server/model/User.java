package com.odepoi.server.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String username;
    private String email;
    private String provider;
    private String providerId;
    private String avatarUrl;
    private String bio;
    private String refreshToken;
    private Profile profile;

    @Data
    public static class Profile {
        private Date dateOfBirth;
        private List<String> hobbies;
        private Place place;
    }

    @Data
    public static class Place {
        private String city;
        private String state;
        private String country;
    }
}
