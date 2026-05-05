package com.bus.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO for adding a bus
 * Maps to original: service.addBus(new Bus(id, num, src, dest))
 */
public class BusRequest {

    @NotBlank(message = "Bus number is required")
    private String number;

    @NotBlank(message = "Source is required")
    private String source;

    @NotBlank(message = "Destination is required")
    private String destination;

    public BusRequest() {}

    public BusRequest(String number, String source, String destination) {
        this.number = number;
        this.source = source;
        this.destination = destination;
    }

    public String getNumber() { return number; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }

    public void setNumber(String number) { this.number = number; }
    public void setSource(String source) { this.source = source; }
    public void setDestination(String destination) { this.destination = destination; }
}
