package com.rafael.todo.db;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseInitializer {
    public static void initialize() {
        var sql = "CREATE TABLE IF NOT EXISTS tasks (" +
                "id serial primary key," +
                "title varchar(255) not null," +
                "completed boolean not null default false," +
                "created_at timestamp not null default current_timestamp ," +
                "updated_at timestamp default now()" +
                ")";

        try (Connection conn = DB.connect(); var stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tabela verifica/criada com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Falha ao inicializar banco (verifique se o Docker esta rodando)", e);
        }
    }
}
