package com.bus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Bus Entity - JPA mapped to SQLite "buses" table
 * All original fields preserved: id, number, source, destination
 */
@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Bus number is required")
    @Column(nullable = false, unique = true)
    private String number;

    @NotBlank(message = "Source is required")
    @Column(nullable = false)
    private String source;

    @NotBlank(message = "Destination is required")
    @Column(nullable = false)
    private String destination;

    // Status field to support tracking (same as original: "Running 🚍")
    @Column(nullable = false)
    private String status = "Running";

    // Default constructor (required by JPA)
    public Bus() {}

    // Constructor matching original: Bus(number, source, destination)
    public Bus(String number, String source, String destination) {
        this.number = number;
        this.source = source;
        this.destination = destination;
        this.status = "Running";
    }

    // Getters
    public Long getId() { return id; }
    public String getNumber() { return number; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getStatus() { return status; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNumber(String number) { this.number = number; }
    public void setSource(String source) { this.source = source; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setStatus(String status) { this.status = status; }
}
