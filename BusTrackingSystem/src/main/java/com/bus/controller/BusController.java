package com.bus.controller;

import com.bus.dto.BusRequest;
import com.bus.dto.LoginRequest;
import com.bus.dto.TrackResponse;
import com.bus.model.Bus;
import com.bus.service.BusService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * BusController - REST API
 *
 * Endpoints mapped from original console menu:
 *   POST   /api/auth/login       → case: login check
 *   POST   /api/buses            → case 1: Add Bus
 *   GET    /api/buses            → case 2: View All Buses
 *   GET    /api/buses/{id}/track → case 3: Track Bus
 *   DELETE /api/buses/{id}       → case 4: Delete Bus
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BusController {

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

    // ── POST /api/auth/login ─────────────────────────────────────────────────
    // Original: service.login(user, pass) → if(!service.login()) { "Invalid login!" }
    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        busService.login(request);
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Login successful! Welcome, Admin."
        ));
    }

    // ── POST /api/buses ──────────────────────────────────────────────────────
    // Original case 1: service.addBus(new Bus(id, num, src, dest))
    @PostMapping("/buses")
    public ResponseEntity<Map<String, Object>> addBus(@Valid @RequestBody BusRequest request) {
        Bus saved = busService.addBus(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "success", true,
                "message", "Bus added successfully!",
                "bus", saved
        ));
    }

    // ── GET /api/buses ───────────────────────────────────────────────────────
    // Original case 2: service.showAllBuses()
    @GetMapping("/buses")
    public ResponseEntity<Map<String, Object>> getAllBuses() {
        List<Bus> buses = busService.showAllBuses();
        if (buses.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "No buses available.",
                    "buses", buses
            ));
        }
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Buses fetched successfully.",
                "buses", buses
        ));
    }

    // ── GET /api/buses/{id}/track ────────────────────────────────────────────
    // Original case 3: service.trackBus(id)
    @GetMapping("/buses/{id}/track")
    public ResponseEntity<Map<String, Object>> trackBus(@PathVariable Long id) {
        TrackResponse track = busService.trackBus(id);
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Tracking Bus: " + track.getBusNumber(),
                "tracking", track
        ));
    }

    // ── DELETE /api/buses/{id} ───────────────────────────────────────────────
    // Original case 4: service.deleteBus(id)
    @DeleteMapping("/buses/{id}")
    public ResponseEntity<Map<String, Object>> deleteBus(@PathVariable Long id) {
        busService.deleteBus(id);
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Bus removed successfully."
        ));
    }
}
