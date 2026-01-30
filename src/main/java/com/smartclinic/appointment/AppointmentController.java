package com.smartclinic.appointment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Q25: Retrieves all appointments booked by a patient
    @GetMapping("/patient")
    public List<Appointment> getPatientAppointments(@RequestParam String email) {
        return appointmentRepository.findByPatientEmail(email);
    }
}
