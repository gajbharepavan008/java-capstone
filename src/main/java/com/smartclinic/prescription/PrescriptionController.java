package com.smartclinic.prescription;

import com.smartclinic.appointment.Appointment;
import com.smartclinic.appointment.AppointmentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Q7: POST endpoint saves a prescription with token and request body validation
    // Q7: Returns structured success or error messages using ResponseEntity
    @PostMapping
    public ResponseEntity<?> createPrescription(
            @RequestHeader(value = "Authorization", required = false) String token,
            @Valid @RequestBody PrescriptionRequest request,
            BindingResult bindingResult) {

        if (token == null) { // Simple check, normally verify signature
            return ResponseEntity.status(401).body("Unauthorized");
        }

        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body("Validation failed: " + bindingResult.getAllErrors());
        }

        // Map DTO to Entity
        Prescription prescription = new Prescription();
        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElse(null);

        if (appointment == null) {
            return ResponseEntity.badRequest().body("Appointment not found");
        }

        prescription.setAppointment(appointment);
        prescription.setMedication(request.getMedication());
        prescription.setInstructions(request.getInstructions());

        prescriptionRepository.save(prescription);

        return ResponseEntity.ok("Prescription created successfully");
    }

    // Inner DTO for Request Body
    public static class PrescriptionRequest {
        @jakarta.validation.constraints.NotNull
        private Long appointmentId;

        @jakarta.validation.constraints.NotEmpty
        private String medication;

        private String instructions;

        // Getters Setters
        public Long getAppointmentId() {
            return appointmentId;
        }

        public void setAppointmentId(Long appointmentId) {
            this.appointmentId = appointmentId;
        }

        public String getMedication() {
            return medication;
        }

        public void setMedication(String medication) {
            this.medication = medication;
        }

        public String getInstructions() {
            return instructions;
        }

        public void setInstructions(String instructions) {
            this.instructions = instructions;
        }
    }
}
