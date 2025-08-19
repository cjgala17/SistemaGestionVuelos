package com.vuelos.repository;

import com.vuelos.entity.Pilot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PilotRepository extends JpaRepository<Pilot, Integer> {
    Optional<Pilot> findByLicenseNumber(String licenseNumber);
}
