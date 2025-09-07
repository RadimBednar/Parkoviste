package com.ness.Parkoviste.model;

import java.time.LocalDateTime;

public class Reservation {
    private Long id;
    private Long userId;
    private String spotCode;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Reservation() { }

    public Reservation(Long id, Long userId, String spotCode,
                       LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.userId = userId;
        this.spotCode = spotCode;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // --- getters & setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getSpotCode() { return spotCode; }
    public void setSpotCode(String spotCode) { this.spotCode = spotCode; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
}
