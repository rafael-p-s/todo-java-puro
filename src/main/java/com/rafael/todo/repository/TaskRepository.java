package com.rafael.todo.repository;

import com.rafael.todo.db.DB;
import com.rafael.todo.model.Task;

import java.sql.SQLException;
import java.sql.Statement;

public class TaskRepository {
    public void create(Task task) {
        var sql = "INSERT INTO tasks(title) " +
                "VALUES(?)";

        try (var conn = DB.connect();
             var pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            pstmt.setString(1, task.getTitle());
            // If I need to pass LocalDataTime for JDBC I need to use: pstmt.setTimestamp(#,TimeStamp.valueOf(task.getCreated_at));
            int insertedRow = pstmt.executeUpdate();
            if (insertedRow > 0) {
                try (var rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        task.setId(rs.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
