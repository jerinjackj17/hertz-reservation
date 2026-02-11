// package com.assignment3.hertzreservation.repository;

// import com.assignment3.hertzreservation.domain.enums.*;
// import com.assignment3.hertzreservation.domain.product.Product;
// import com.assignment3.hertzreservation.domain.product.Vehicle;

// import java.math.BigDecimal;
// import java.time.LocalDate;
// import java.util.ArrayList;
// import java.util.List;

// public class ProductInventory {

//     private ProductInventory() {
//     }

//     public static List<Product> loadInventory() {

//         List<Product> list = new ArrayList<>();

//         list.add(build(1, VehicleCategory.VAN, VehicleSize.SMALL, VehicleType.SEDAN,
//                 DriveType.TWO_WHEEL, DurationType.HOURLY, "35", "2026-02-01", "2026-02-28"));

//         list.add(build(2, VehicleCategory.VAN, VehicleSize.MEDIUM, VehicleType.SEDAN,
//                 DriveType.TWO_WHEEL, DurationType.HOURLY, "45", "2026-02-01", "2026-02-28"));

//         list.add(build(3, VehicleCategory.VAN, VehicleSize.LARGE, VehicleType.SEDAN,
//                 DriveType.TWO_WHEEL, DurationType.HOURLY, "60", "2026-02-01", "2026-02-28"));

//         list.add(build(4, VehicleCategory.VAN, VehicleSize.SMALL, VehicleType.SEDAN,
//                 DriveType.ALL_WHEEL, DurationType.HOURLY, "42", "2026-03-01", "2026-03-31"));

//         list.add(build(5, VehicleCategory.VAN, VehicleSize.MEDIUM, VehicleType.SEDAN,
//                 DriveType.ALL_WHEEL, DurationType.DAILY, "155", "2026-03-01", "2026-04-30"));

//         list.add(build(6, VehicleCategory.VAN, VehicleSize.LARGE, VehicleType.SEDAN,
//                 DriveType.ALL_WHEEL, DurationType.DAILY, "210", "2026-03-01", "2026-04-30"));

//         list.add(build(7, VehicleCategory.CAR, VehicleSize.SMALL, VehicleType.SEDAN,
//                 DriveType.TWO_WHEEL, DurationType.HOURLY, "30", "2026-02-15", "2026-03-15"));

//         list.add(build(8, VehicleCategory.CAR, VehicleSize.MEDIUM, VehicleType.SEDAN,
//                 DriveType.TWO_WHEEL, DurationType.HOURLY, "40", "2026-02-15", "2026-03-15"));

//         list.add(build(9, VehicleCategory.CAR, VehicleSize.LARGE, VehicleType.SEDAN,
//                 DriveType.TWO_WHEEL, DurationType.DAILY, "135", "2026-04-01", "2026-05-31"));

//         list.add(build(10, VehicleCategory.CAR, VehicleSize.SMALL, VehicleType.TWO_DOOR,
//                 DriveType.TWO_WHEEL, DurationType.HOURLY, "38", "2026-04-01", "2026-04-30"));

//         list.add(build(11, VehicleCategory.CAR, VehicleSize.MEDIUM, VehicleType.TWO_DOOR,
//                 DriveType.ALL_WHEEL, DurationType.HOURLY, "55", "2026-05-01", "2026-06-30"));

//         list.add(build(12, VehicleCategory.CAR, VehicleSize.LARGE, VehicleType.SPORTS,
//                 DriveType.ALL_WHEEL, DurationType.HOURLY, "85", "2026-06-01", "2026-06-30"));

//         list.add(build(13, VehicleCategory.SUV, VehicleSize.SMALL, VehicleType.SEDAN,
//                 DriveType.ALL_WHEEL, DurationType.HOURLY, "60", "2026-03-01", "2026-03-31"));

//         list.add(build(14, VehicleCategory.SUV, VehicleSize.MEDIUM, VehicleType.SEDAN,
//                 DriveType.ALL_WHEEL, DurationType.DAILY, "180", "2026-04-01", "2026-05-31"));

//         list.add(build(15, VehicleCategory.SUV, VehicleSize.LARGE, VehicleType.SEDAN,
//                 DriveType.ALL_WHEEL, DurationType.DAILY, "230", "2026-05-01", "2026-06-30"));

//         list.add(build(16, VehicleCategory.SUV, VehicleSize.MEDIUM, VehicleType.SPORTS,
//                 DriveType.ALL_WHEEL, DurationType.HOURLY, "90", "2026-06-01", "2026-07-31"));

//         list.add(build(17, VehicleCategory.TRUCK, VehicleSize.SMALL, VehicleType.TWO_DOOR,
//                 DriveType.TWO_WHEEL, DurationType.HOURLY, "50", "2026-02-01", "2026-03-31"));

//         list.add(build(18, VehicleCategory.TRUCK, VehicleSize.MEDIUM, VehicleType.TWO_DOOR,
//                 DriveType.TWO_WHEEL, DurationType.DAILY, "165", "2026-04-01", "2026-05-31"));

//         list.add(build(19, VehicleCategory.TRUCK, VehicleSize.LARGE, VehicleType.TWO_DOOR,
//                 DriveType.ALL_WHEEL, DurationType.DAILY, "260", "2026-06-01", "2026-08-31"));

//         list.add(build(20, VehicleCategory.TRUCK, VehicleSize.LARGE, VehicleType.SPORTS,
//                 DriveType.ALL_WHEEL, DurationType.HOURLY, "110", "2026-07-01", "2026-08-31"));

//         return list;
//     }

//     private static Product build(
//             int id,
//             VehicleCategory category,
//             VehicleSize size,
//             VehicleType type,
//             DriveType driveType,
//             DurationType duration,
//             String price,
//             String validFrom,
//             String validTo
//     ) {

//         Vehicle vehicle = new Vehicle(category, size, type, driveType);

//         return new Product(
//                 id,
//                 vehicle,
//                 duration,
//                 new BigDecimal(price),
//                 LocalDate.parse(validFrom),
//                 LocalDate.parse(validTo)
//         );
//     }
// }
