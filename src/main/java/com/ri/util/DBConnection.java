package com.ri.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:sqlserver://localhost\\SQLEXPRESS:1433;"
        + "databaseName=recursos_humanos;"
        + "encrypt=true;"
        + "trustServerCertificate=true;";

    private static final String USER = "sa"; 
    private static final String PASS = "12345"; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
