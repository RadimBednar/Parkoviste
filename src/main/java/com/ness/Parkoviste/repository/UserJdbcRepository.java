package com.ness.Parkoviste.repository;

import com.ness.Parkoviste.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserJdbcRepository {

    private final JdbcTemplate jdbc;

    public UserJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<User> findAll() {
        return jdbc.query(
                "SELECT id, name, license_plate FROM users",
                (rs, rowNum) -> new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("license_plate")
                )
        );
    }

    public User findById(long id) {
        var results = jdbc.query(
                "SELECT id, name, license_plate FROM users WHERE id = ?",
                (rs, rowNum) -> new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("license_plate")
                ),
                id
        );
        return results.isEmpty() ? null : results.get(0);
    }

    public int insert(User u) {
        return jdbc.update(
                "INSERT INTO users(name, license_plate) VALUES (?, ?)",
                u.getName(), u.getLicensePlate()
        );
    }

    public int deleteById(long id) {
        return jdbc.update("DELETE FROM users WHERE id = ?", id);
    }
}
