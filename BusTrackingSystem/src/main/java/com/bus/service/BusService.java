package com.bus.service;

import com.bus.dto.BusRequest;
import com.bus.dto.LoginRequest;
import com.bus.dto.TrackResponse;
import com.bus.exception.BusNotFoundException;
import com.bus.exception.DuplicateBusException;
import com.bus.exception.InvalidLoginException;
import com.bus.model.Bus;
import com.bus.repository.BusRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * BusService - Spring Boot version of the original BusService.java
 *
 * ALL original logic is preserved:
 *   - login(user, pass)         → throws InvalidLoginException on failure
 *   - addBus(bus)               → persisted via JPA to SQLite instead of ArrayList
 *   - showAllBuses()            → returns List<Bus> from SQLite
 *   - trackBus(id)              → returns TrackResponse instead of printing
 *   - deleteBus(id)             → uses JPA deleteById against SQLite
 */
@Service
public class BusService {

    // ── Original hardcoded credentials (unchanged) ──
    private final String ADMIN = "admin";
    private final String PASSWORD = "1234";

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    /**
     * Original: public boolean login(String user, String pass)
     * Now throws InvalidLoginException instead of returning false
     */
    public boolean login(LoginRequest request) {
        if (!request.getUsername().equals(ADMIN) || !request.getPassword().equals(PASSWORD)) {
            throw new InvalidLoginException();
        }
        return true;
    }

    /**
     * Original: public void addBus(Bus bus)
     * Now persists to SQLite via JPA; throws DuplicateBusException on duplicate number
     */
    public Bus addBus(BusRequest request) {
        if (busRepository.existsByNumber(request.getNumber())) {
            throw new DuplicateBusException(request.getNumber());
        }
        Bus bus = new Bus(request.getNumber(), request.getSource(), request.getDestination());
        return busRepository.save(bus);
    }

    /**
     * Original: public void showAllBuses()
     * Now returns List<Bus> from SQLite instead of printing to console
     */
    public List<Bus> showAllBuses() {
        return busRepository.findAll();
    }

    /**
     * Original: public void trackBus(int id)
     * Now returns TrackResponse; throws BusNotFoundException instead of printing
     */
    public TrackResponse trackBus(Long id) {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new BusNotFoundException(id));
        return new TrackResponse(bus.getId(), bus.getNumber(), bus.getSource(), bus.getDestination(), bus.getStatus());
    }

    /**
     * Original: public void deleteBus(int id)
     * Now throws BusNotFoundException if bus does not exist in SQLite
     */
    public void deleteBus(Long id) {
        if (!busRepository.existsById(id)) {
            throw new BusNotFoundException(id);
        }
        busRepository.deleteById(id);
    }
}
