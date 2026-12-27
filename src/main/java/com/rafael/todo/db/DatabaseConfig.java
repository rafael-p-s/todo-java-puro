package com.rafael.todo.db;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

// This class have the responsibility to load the setup of DB using the information on db.properties file.

public class DatabaseConfig {
    private static final Properties properties = new Properties();

    static{
        try (InputStream input = DatabaseConfig.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find db.properties");
                System.exit(1);
            }
            // Load the properties file
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // Return the URL from DB
    public static String getDbUrl() {
        return properties.getProperty("db.url");
    }
    // Return the user name
    public static String getDbUsername() {
        return properties.getProperty("db.username");
    }
    // Return the password
    public static String getDbUserpassword() {
        return properties.getProperty("db.password");
    }
}