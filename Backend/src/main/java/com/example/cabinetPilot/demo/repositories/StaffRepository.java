package com.example.cabinetPilot.demo.repositories;

import com.example.cabinetPilot.demo.entities.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<Staff,Integer> {
    boolean existsByEmail(String email);
    boolean existsByLogin(String login);

}
