package com.assignment3.hertzreservation.dao.mysql;

import com.assignment3.hertzreservation.dao.ProductDtoService;
import com.assignment3.hertzreservation.domain.enums.*;
import com.assignment3.hertzreservation.domain.product.Product;
import com.assignment3.hertzreservation.domain.product.Vehicle;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductMySQLDtoServiceImpl implements ProductDtoService {

    // basic connection details
    private static final String URL = "jdbc:mysql://localhost:3306/hertz_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";

    @Override
    public List<Product> findProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        // simple JDBC flow
        try (
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                // build vehicle first
                Vehicle vehicle = new Vehicle(
                        VehicleCategory.valueOf(rs.getString("category")),
                        VehicleSize.valueOf(rs.getString("size")),
                        VehicleType.valueOf(rs.getString("type")),
                        DriveType.valueOf(rs.getString("drive_type"))
                );

                // then build product
                Product product = new Product(
                        rs.getInt("product_id"),
                        vehicle,
                        DurationType.valueOf(rs.getString("duration")),
                        rs.getBigDecimal("price"),
                        rs.getDate("valid_from").toLocalDate(),
                        rs.getDate("valid_to").toLocalDate()
                );

                products.add(product);
            }

        } catch (Exception e) {
            e.printStackTrace(); // simple logging for now
        }

        return products;
    }
}
