package com.electricity.electricity_bill_system.exception;

import java.time.LocalDate;

public class ErrorResponse {

    private int status;
    private String message;
    private LocalDate timestamp;

    // Constructor
    public ErrorResponse(int status, String message, LocalDate timestamp) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }

    // Getters
    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public LocalDate getTimestamp() { return timestamp; }

    // Setters
    public void setStatus(int status) { this.status = status; }
    public void setMessage(String message) { this.message = message; }
    public void setTimestamp(LocalDate timestamp) { this.timestamp = timestamp; }
}
