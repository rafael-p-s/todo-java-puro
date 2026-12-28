package com.rafael.todo;


import com.rafael.todo.db.DatabaseInitializer;

public class Main {
    public static void main(String[] args) {
        try {
            DatabaseInitializer.initialize();
            System.out.println("Connected to the PostgreSQL database.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}