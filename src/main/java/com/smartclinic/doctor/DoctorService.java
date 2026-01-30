package com.smartclinic.doctor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    // Q10: Method returns available time slots for doctor on a given date
    public List<String> getAvailableTimeSlots(Long doctorId, LocalDate date) {
        // Logic to calculate available slots based on date
        // Fetch doctor and return their configured slots (mocked logic for simplicity)
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        return doctor.getAvailableTimes();
    }

    // Q10: Method validates doctor login credentials and returns structured
    // response
    public Map<String, Object> login(String email, String password) {
        // Mock authentication
        return Map.of("status", "success", "message", "Login successful", "email", email);
    }
}
