package com.smartclinic;

import com.smartclinic.appointment.Appointment;
import com.smartclinic.appointment.AppointmentRepository;
import com.smartclinic.doctor.Doctor;
import com.smartclinic.doctor.DoctorRepository;
import com.smartclinic.patient.Patient;
import com.smartclinic.patient.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    public DataLoader(DoctorRepository doctorRepository, PatientRepository patientRepository,
            AppointmentRepository appointmentRepository) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create Doctors
        Doctor d1 = new Doctor("Dr. Smith", "Cardiology", "smith@clinic.com", "pass123");
        d1.setAvailableTimes(List.of("09:00", "10:00", "11:00"));

        Doctor d2 = new Doctor("Dr. Jones", "Dermatology", "jones@clinic.com", "pass123");
        d2.setAvailableTimes(List.of("14:00", "15:00"));

        doctorRepository.saveAll(List.of(d1, d2));

        // Create Patients
        Patient p1 = new Patient("John", "Doe", "john@avg.com", "555-0101", "pass123");
        Patient p2 = new Patient("Jane", "Doe", "jane@avg.com", "555-0102", "pass123");
        Patient p3 = new Patient("Alice", "Wonder", "alice@wonder.com", "555-0103", "pass123");
        Patient p4 = new Patient("Bob", "Builder", "bob@build.com", "555-0104", "pass123");
        Patient p5 = new Patient("Charlie", "Chaplin", "charlie@chap.com", "555-0105", "pass123");

        patientRepository.saveAll(List.of(p1, p2, p3, p4, p5));

        // Create Appointments
        Appointment a1 = new Appointment();
        a1.setDoctor(d1);
        a1.setPatient(p1);
        a1.setAppointmentTime(LocalDateTime.now().plusDays(1).withHour(10).withMinute(0));
        a1.setStatus("BOOKED");

        appointmentRepository.save(a1);

        System.out.println("Data Loaded!");
    }
}
