package com.assignment3.hertzreservation;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class TestMongoConnection {

    public static void main(String[] args) {

        // default local MongoDB connection
        MongoClient mongoClient =
                MongoClients.create("mongodb://localhost:27017");

        System.out.println("MongoDB connected");

        mongoClient.close();
    }
}
