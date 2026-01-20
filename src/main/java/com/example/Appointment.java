package com.example;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single appointment for a pet.
 */
public class Appointment implements Serializable {
    private String type;          // Appointment type (vet visit, vaccination, grooming)
    private LocalDateTime dateTime; // Date and time of appointment
    private String notes;         // Optional notes

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Appointment(String type, LocalDateTime dateTime, String notes) {
        this.type = type;
        this.dateTime = dateTime;
        this.notes = notes;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Appointment: " + type +
                " | Date & Time: " + dateTime.format(FORMATTER) +
                (notes != null && !notes.isEmpty() ? " | Notes: " + notes : "");
    }
}
