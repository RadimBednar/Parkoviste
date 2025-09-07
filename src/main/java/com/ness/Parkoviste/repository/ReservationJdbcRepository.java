package com.ness.Parkoviste.repository;

import com.ness.Parkoviste.model.Reservation;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class ReservationJdbcRepository {

    private final JdbcTemplate jdbc;

    public ReservationJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Reservation> findAll() {
        String sql = "SELECT id, user_id, spot_code, start_time, end_time " +
                "FROM reservations ORDER BY id";
        return jdbc.query(sql, (rs, rn) -> new Reservation(
                rs.getLong("id"),
                rs.getLong("user_id"),
                rs.getString("spot_code"),
                rs.getTimestamp("start_time").toLocalDateTime(),
                rs.getTimestamp("end_time").toLocalDateTime()
        ));
    }

    public Reservation findById(long id) {
        String sql = "SELECT id, user_id, spot_code, start_time, end_time " +
                "FROM reservations WHERE id = ?";
        var list = jdbc.query(sql, (rs, rn) -> new Reservation(
                rs.getLong("id"),
                rs.getLong("user_id"),
                rs.getString("spot_code"),
                rs.getTimestamp("start_time").toLocalDateTime(),
                rs.getTimestamp("end_time").toLocalDateTime()
        ), id);
        return list.isEmpty() ? null : list.get(0);
    }

    public Reservation insert(Reservation r) {
        String sql = "INSERT INTO reservations (user_id, spot_code, start_time, end_time) " +
                "VALUES (?,?,?,?)";
        jdbc.update(sql,
                r.getUserId(),
                r.getSpotCode(),
                Timestamp.valueOf(r.getStartTime()),
                Timestamp.valueOf(r.getEndTime())
        );
        Long id = jdbc.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
        r.setId(id);
        return r;
    }

    public int deleteById(long id) {
        return jdbc.update("DELETE FROM reservations WHERE id = ?", id);
    }

    /** true = existuje překryv termínu na stejném místě */
    public boolean existsOverlap(String spotCode, LocalDateTime start, LocalDateTime end) {
        String sql = """
                SELECT COUNT(*) 
                FROM reservations 
                WHERE spot_code = ?
                  AND NOT (end_time <= ? OR start_time >= ?)
                """;
        Integer cnt = jdbc.queryForObject(sql, Integer.class,
                spotCode, Timestamp.valueOf(start), Timestamp.valueOf(end));
        return cnt != null && cnt > 0;
    }
}
