package com.cyberbullying.util;

import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class MongoDBUtil {

    private static final String CONNECTION_STRING = "mongodb://127.0.0.1:27017";
    private static final String DATABASE_NAME = "cyberbullyingDB";
    private static MongoClient mongoClient = null;

    // Get database connection
    public static MongoDatabase getDatabase() {
        if (mongoClient == null) {
            mongoClient = MongoClients.create(CONNECTION_STRING);
        }
        return mongoClient.getDatabase(DATABASE_NAME);
    }

    // Get comments collection
    public static MongoCollection<Document> getCommentsCollection() {
        return getDatabase().getCollection("comments");
    }

    // Test connection
    public static void main(String[] args) {
        try {
            MongoCollection<Document> comments = getCommentsCollection();
            System.out.println("Connected to database: " + getDatabase().getName());
            System.out.println("Using collection: " + comments.getNamespace());

            // Print all existing comments
            System.out.println("All comments in collection:");
            for (Document doc : comments.find()) {
                System.out.println(doc.toJson());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
