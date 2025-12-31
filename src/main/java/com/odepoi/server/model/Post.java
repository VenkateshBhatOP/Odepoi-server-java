package com.odepoi.server.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "posts")
public class Post {
    @Id
    private String id;

    @Field("author")
    private String authorId;

    @Field("trip")
    private String tripId;

    private String text;
    private List<Media> media;

    private Integer likeCount = 0;
    private Integer commentCount = 0;

    private Date createdAt;
    private Date updatedAt;

    @Data
    public static class Media {
        private String url;
        private String type; // image, video
    }
}
