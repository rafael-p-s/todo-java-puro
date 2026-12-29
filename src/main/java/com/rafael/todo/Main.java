package com.rafael.todo;


import com.rafael.todo.db.DatabaseInitializer;
import com.rafael.todo.model.Task;
import com.rafael.todo.repository.TaskRepository;

public class Main {
    public static void main(String[] args) {
        try {
            DatabaseInitializer.initialize();
            System.out.println("Connected to the PostgreSQL database.");
            var repository = new TaskRepository(); // Start
            var task = new Task("Aprender JDBC puro na pratica."); // Receve
            repository.create(task); // Create
            System.out.println("Tarefa salva com ID: " + task.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}