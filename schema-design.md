# Schema Design

## Database: `smart_clinic_db`

### 1. Table: `patient`
Stores patient personal and login information.

| Field | Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique Patient ID |
| `email` | VARCHAR(100) | UNIQUE, NOT NULL | Login Email |
| `password_hash` | VARCHAR(255) | NOT NULL | Encrypted Password |
| `first_name` | VARCHAR(50) | NOT NULL | First Name |
| `last_name` | VARCHAR(50) | NOT NULL | Last Name |
| `phone_number` | VARCHAR(15) | | Contact Number |

### 2. Table: `doctor`
Stores doctor profiles and credentials.

| Field | Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique Doctor ID |
| `email` | VARCHAR(100) | UNIQUE, NOT NULL | Login Email |
| `speciality` | VARCHAR(50) | NOT NULL | Medical Speciality |
| `available_times` | JSON/TEXT | | Available slots config |
| `name` | VARCHAR(100) | NOT NULL | Doctor Name |

### 3. Table: `appointment`
Links patients and doctors for scheduled visits.

| Field | Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique Appointment ID |
| `doctor_id` | BIGINT | FOREIGN KEY (doctor.id) | Assigned Doctor |
| `patient_id` | BIGINT | FOREIGN KEY (patient.id) | Patient Booking |
| `appointment_time` | DATETIME | NOT NULL | Scheduled Time |
| `status` | VARCHAR(20) | DEFAULT 'BOOKED' | Status (BOOKED, COMPLETED) |

### 4. Table: `prescription`
Records medication issuance.

| Field | Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique ID |
| `appointment_id` | BIGINT | FOREIGN KEY (appointment.id) | Linked Appointment |
| `medication` | VARCHAR(255) | NOT NULL | Medicine Name/Dosage |
| `instructions` | TEXT | | Usage Instructions |
