package com.odepoi.server.impl;

import com.odepoi.server.service.Healthservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.bson.Document;

@Service
public class HealthserviceImpl implements Healthservice {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public boolean connectToDatabase() {
        try {
            // Run a ping command to check connectivity
            mongoTemplate.getDb().runCommand(new Document("ping", 1));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}