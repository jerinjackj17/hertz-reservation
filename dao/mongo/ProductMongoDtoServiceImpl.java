package com.assignment3.hertzreservation.dao.mongo;

import com.assignment3.hertzreservation.dao.ProductDtoService;
import com.assignment3.hertzreservation.domain.enums.*;
import com.assignment3.hertzreservation.domain.product.Product;
import com.assignment3.hertzreservation.domain.product.Vehicle;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductMongoDtoServiceImpl implements ProductDtoService {

    @Override
    public List<Product> findProducts() {

        List<Product> products = new ArrayList<>();

        // create mongo connection
        MongoClient mongoClient =
                MongoClients.create("mongodb://localhost:27017");

        MongoDatabase database = mongoClient.getDatabase("hertz_db");
        MongoCollection<Document> collection =
                database.getCollection("products");

        for (Document doc : collection.find()) {

            // build vehicle
            Vehicle vehicle = new Vehicle(
                    VehicleCategory.valueOf(doc.getString("category")),
                    VehicleSize.valueOf(doc.getString("size")),
                    VehicleType.valueOf(doc.getString("type")),
                    DriveType.valueOf(doc.getString("driveType"))
            );

            // build product
            Product product = new Product(
                    doc.getInteger("productId"),
                    vehicle,
                    DurationType.valueOf(doc.getString("duration")),
                    BigDecimal.valueOf(doc.getInteger("price")),
                    LocalDate.parse(doc.getString("validFrom")),
                    LocalDate.parse(doc.getString("validTo"))
            );

            products.add(product);
        }

        mongoClient.close();

        return products;
    }
}
