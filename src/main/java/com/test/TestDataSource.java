package com.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TestDataSource {
    public static void main(String[] args) throws SQLException {
        MySqlDataManager dm = new MySqlDataManager(
                "northwind",   // your schema name from Workbench
                "user67",
                "yearup25"    // or whatever you set
        );

        try (Connection conn = dm.getConnection()) {
            System.out.println("Connected to MySQL with DataSource!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        String sql =  """
        SELECT p.ProductID, p.ProductName, c.CategoryName, p.UnitPrice
        FROM products p
        JOIN categories c ON p.CategoryID = c.CategoryID
        WHERE p.UnitPrice < 20
        LIMIT 20;
        """;
        try (Connection conn = dm.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("=== SAMPLE PRODUCTS + CATEGORIES ===");

            while (rs.next()) {
                int id = rs.getInt("ProductID");
                String name = rs.getString("ProductName");
                String category = rs.getString("CategoryName");
                double price = rs.getDouble("UnitPrice");

                System.out.printf("ID: %-3d | %-30s | %-20s | $%.2f%n", id, name, category, price);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("\nDone");

    }
}

