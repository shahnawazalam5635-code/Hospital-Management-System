import java.util.ArrayList;
import java.util.Scanner;

// Patient class to represent a patient
class Patient {
    private int id;
    private String name;
    private int age;
    private String disease;

    public Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDisease() { return disease; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDisease(String disease) { this.disease = disease; }

    @Override
    public String toString() {
        return "Patient ID: " + id + ", Name: " + name + ", Age: " + age + ", Disease: " + disease;
    }
}

// Doctor class to represent a doctor
class Doctor {
    private int id;
    private String name;
    private String specialization;

    public Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }

    public void setName(String name) { this.name = name; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    @Override
    public String toString() {
        return "Doctor ID: " + id + ", Name: " + name + ", Specialization: " + specialization;
    }
}

// Appointment class to represent an appointment
class Appointment {
    private int id;
    private Patient patient;
    private Doctor doctor;
    private String date;

    public Appointment(int id, Patient patient, Doctor doctor, String date) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    // Getters and setters
    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public String getDate() { return date; }

    public void setDate(String date) { this.date = date; }

    @Override
    public String toString() {
        return "Appointment ID: " + id + ", Patient: " + patient.getName() + ", Doctor: " + doctor.getName() + ", Date: " + date;
    }
}

// Hospital class to manage patients, doctors, and appointments
class Hospital {
    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();
    private int patientIdCounter = 1;
    private int doctorIdCounter = 1;
    private int appointmentIdCounter = 1;

    // Patient management
    public void addPatient(String name, int age, String disease) {
        Patient patient = new Patient(patientIdCounter++, name, age, disease);
        patients.add(patient);
        System.out.println("Patient added: " + patient);
    }

    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            for (Patient p : patients) {
                System.out.println(p);
            }
        }
    }

    public Patient findPatientById(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void updatePatient(int id, String name, int age, String disease) {
        Patient p = findPatientById(id);
        if (p != null) {
            p.setName(name);
            p.setAge(age);
            p.setDisease(disease);
            System.out.println("Patient updated: " + p);
        } else {
            System.out.println("Patient not found.");
        }
    }

    public void deletePatient(int id) {
        Patient p = findPatientById(id);
        if (p != null) {
            patients.remove(p);
            System.out.println("Patient deleted.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Doctor management
    public void addDoctor(String name, String specialization) {
        Doctor doctor = new Doctor(doctorIdCounter++, name, specialization);
        doctors.add(doctor);
        System.out.println("Doctor added: " + doctor);
    }

    public void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
        } else {
            for (Doctor d : doctors) {
                System.out.println(d);
            }
        }
    }

    public Doctor findDoctorById(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    // Appointment management
    public void scheduleAppointment(int patientId, int doctorId, String date) {
        Patient patient = findPatientById(patientId);
        Doctor doctor = findDoctorById(doctorId);
        if (patient != null && doctor != null) {
            Appointment appointment = new Appointment(appointmentIdCounter++, patient, doctor, date);
            appointments.add(appointment);
            System.out.println("Appointment scheduled: " + appointment);
        } else {
            System.out.println("Patient or Doctor not found.");
        }
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment a : appointments) {
                System.out.println(a);
            }
        }
    }
}

// Main class with menu-driven interface
public class HospitalManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hospital hospital = new Hospital();

        while (true) {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Add Doctor");
            System.out.println("6. View Doctors");
            System.out.println("7. Schedule Appointment");
            System.out.println("8. View Appointments");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter patient name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter patient age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter patient disease: ");
                    String disease = scanner.nextLine();
                    hospital.addPatient(name, age, disease);
                    break;
                case 2:
                    hospital.viewPatients();
                    break;
                case 3:
                    System.out.print("Enter patient ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new age: ");
                    int newAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new disease: ");
                    String newDisease = scanner.nextLine();
                    hospital.updatePatient(updateId, newName, newAge, newDisease);
                    break;
                case 4:
                    System.out.print("Enter patient ID to delete: ");
                    int deleteId = scanner.nextInt();
                    hospital.deletePatient(deleteId);
                    break;
                case 5:
                    System.out.print("Enter doctor name: ");
                    String docName = scanner.nextLine();
                    System.out.print("Enter doctor specialization: ");
                    String spec = scanner.nextLine();
                    hospital.addDoctor(docName, spec);
                    break;
                case 6:
                    hospital.viewDoctors();
                    break;
                case 7:
                    System.out.print("Enter patient ID: ");
                    int pId = scanner.nextInt();
                    System.out.print("Enter doctor ID: ");
                    int dId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter appointment date (e.g., 2023-10-01): ");
                    String date = scanner.nextLine();
                    hospital.scheduleAppointment(pId, dId, date);
                    break;
                case 8:
                    hospital.viewAppointments();
                    break;
                case 9:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
