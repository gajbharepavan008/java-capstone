package com.smartclinic.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Q8: Retrieve patient by email using derived query
    Optional<Patient> findByEmail(String email);

    // Q8: Retrieve patient using either email or phone number
    @Query("SELECT p FROM Patient p WHERE p.email = :email OR p.phoneNumber = :phoneNumber")
    Optional<Patient> findByEmailOrPhoneNumber(String email, String phoneNumber);
}
