package database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseMetadataDemo {

    public static void main(String[] args) {

        try (Connection connection = JDBCConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            DatabaseMetaData metadata = connection.getMetaData();

            System.out.println("===== DATABASE INFORMATION =====");

            System.out.println("Database Name: "
                    + metadata.getDatabaseProductName());

            System.out.println("Database Version: "
                    + metadata.getDatabaseProductVersion());

            System.out.println("Driver Name: "
                    + metadata.getDriverName());

            System.out.println("Driver Version: "
                    + metadata.getDriverVersion());

            System.out.println("\n===== DATABASE TABLES =====");

            try (ResultSet tables = metadata.getTables(
                    connection.getCatalog(),
                    null,
                    "%",
                    new String[]{"TABLE"})) {

                while (tables.next()) {
                    System.out.println(
                            "Table: " + tables.getString("TABLE_NAME")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}