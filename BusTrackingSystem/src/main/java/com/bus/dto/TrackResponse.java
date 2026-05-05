package com.bus.dto;

/**
 * Response DTO for tracking a bus
 * Maps to original output of: service.trackBus(id)
 */
public class TrackResponse {

    private Long id;
    private String busNumber;
    private String route;
    private String status;

    public TrackResponse() {}

    public TrackResponse(Long id, String busNumber, String source, String destination, String status) {
        this.id = id;
        this.busNumber = busNumber;
        this.route = source + " → " + destination;
        this.status = status + " 🚍";
    }

    public Long getId() { return id; }
    public String getBusNumber() { return busNumber; }
    public String getRoute() { return route; }
    public String getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    public void setRoute(String route) { this.route = route; }
    public void setStatus(String status) { this.status = status; }
}
