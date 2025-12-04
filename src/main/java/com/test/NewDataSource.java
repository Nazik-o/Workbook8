package com.test;

import org.apache.commons.dbcp2.BasicDataSource;
import javax.sql.DataSource;
import java.sql.*;

public class NewDataSource {
    public static void main(String[] args) {

        // Create the datasource
        BasicDataSource dataSource = new BasicDataSource ();

        // Configure the datasource
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup25");

        // Interact with the database
        doSimpleQuery(dataSource);
    }

    private static void doSimpleQuery (DataSource dataSource) {

        // Create the connection and prepared statement
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(
                             "SELECT customer.first_name, customer.last_name, " +
                                     "address.address, city.city, country.country " +
                                     "FROM customer " +
                                     "LEFT JOIN address " +
                                     " ON (customer.address_id = address.address_id) " +
                                     "LEFT JOIN city " +
                                     " ON (address.city_id = city.city_id) " +
                                     "LEFT JOIN country " +
                                     " ON (city.country_id = country.country_id) " +
                                     "WHERE last_name LIKE 'Ma%' " +
                                     "ORDER BY customer.first_name;");
        ) {

            // Set any required parameters
            preparedStatement.setString(1, "Ma%");
            // Execute the query
            try (ResultSet resultSet =
                         preparedStatement.executeQuery()
            ) {
                // Process the results
                while (resultSet.next()) {
                    System.out.printf(
                            "first_name = %s, last_name = %s;\n",
                            resultSet.getString(1),
                            resultSet.getString(2));
                }
            }
        }
        catch (SQLException e) {
            // This will catch all SQLExceptions occurring
            // in the try block, including those in nested
            // try statements
            e.printStackTrace();
        }
    }
}
