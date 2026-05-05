package com.bus.repository;

import com.bus.model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * BusRepository - JPA replaces the original ArrayList<Bus> storage.
 * Now backed by SQLite via Hibernate.
 */
@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {
    Optional<Bus> findByNumber(String number);
    boolean existsByNumber(String number);
}
