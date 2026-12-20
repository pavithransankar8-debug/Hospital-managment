import java.util.*;

class Person {
    private String personId;
    private String name;
    private int age;
    private String contactNumber;

    public Person(String personId, String name, int age, String contactNumber) {
        this.personId = personId;
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;
    }

    public String getPersonId() { return personId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getContactNumber() { return contactNumber; }

    public void displayDetails() {
        System.out.println("ID: " + personId + " | Name: " + name + " | Age: " + age + " | Contact: " + contactNumber);
    }
}

class Patient extends Person {
    private String complaint;
    private String bloodGroup;

    public Patient(String personId, String name, int age, String contactNumber, String complaint, String bloodGroup) {
        super(personId, name, age, contactNumber);
        this.complaint = complaint;
        this.bloodGroup = bloodGroup;
    }

    public String getPatientId() { return getPersonId(); }
    public String getComplaint() { return complaint; }
    public String getBloodGroup() { return bloodGroup; }

    public void registerPatient() {
        System.out.println("Patient " + getName() + " registered successfully.");
    }

    @Override
    public void displayDetails() {
        System.out.print("[Patient] ");
        super.displayDetails();
        System.out.println("   Complaint: " + complaint + " | Blood Group: " + bloodGroup);
    }
}

class Doctor extends Person {
    private String doctorId;
    private String specialization;
    private boolean availability;

    public Doctor(String personId, String name, int age, String contactNumber, String doctorId, String specialization) {
        super(personId, name, age, contactNumber);
        this.doctorId = doctorId;
        this.specialization = specialization;
        this.availability = true;
    }

    public String getDoctorId() { return doctorId; }
    public String getSpecialization() { return specialization; }
    public boolean isAvailable() { return availability; }
    public void setAvailability(boolean availability) { this.availability = availability; }

    public void consultPatient(Appointment appointment) {
        System.out.println("Doctor " + getName() + " (" + specialization + ") is consulting Patient ID: " + appointment.getPatientId());
    }

    @Override
    public void displayDetails() {
        System.out.print("[Doctor] ");
        super.displayDetails();
        System.out.println("   Doctor ID: " + doctorId + " | Specialization: " + specialization + " | Available: " + (availability ? "Yes" : "No"));
    }
}

class Appointment {
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private int tokenNumber;
    private String status; 

    public Appointment(String appointmentId, String patientId, String doctorId, int tokenNumber) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.tokenNumber = tokenNumber;
        this.status = "Scheduled";
    }

    public String getAppointmentId() { return appointmentId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public int getTokenNumber() { return tokenNumber; }
    public String getStatus() { return status; }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void displayAppointment() {
        System.out.println("Appt ID: " + appointmentId + " | Token: " + tokenNumber + " | Patient ID: " + patientId + 
                " | Doctor ID: " + doctorId + " | Status: " + status);
    }
}
class PatientNode {
    Patient data;
    PatientNode next;

    PatientNode(Patient data) {
        this.data = data;
        this.next = null;
    }
}

class CustomLinkedList {
    private PatientNode head;

    public void insert(Patient patient) {
        PatientNode newNode = new PatientNode(patient);
        if (head == null) {
            head = newNode;
        } else {
            PatientNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public Patient find(String patientId) {
        PatientNode temp = head;
        while (temp != null) {
            if (temp.data.getPatientId().equalsIgnoreCase(patientId)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public boolean delete(String patientId) {
        if (head == null) return false;

        if (head.data.getPatientId().equalsIgnoreCase(patientId)) {
            head = head.next;
            return true;
        }

        PatientNode temp = head;
        while (temp.next != null && !temp.next.data.getPatientId().equalsIgnoreCase(patientId)) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
            return true;
        }
        return false;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("No patient records found.");
            return;
        }
        PatientNode temp = head;
        while (temp != null) {
            temp.data.displayDetails();
            temp = temp.next;
        }
    }

    public int getCount() {
        int count = 0;
        PatientNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
}

class AppointmentNode {
    Appointment data;
    AppointmentNode next;

    AppointmentNode(Appointment data) {
        this.data = data;
        this.next = null;
    }
}

class CustomQueue {
    private AppointmentNode front, rear;
    private int count = 0;

    public void enqueue(Appointment appointment) {
        AppointmentNode newNode = new AppointmentNode(appointment);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    public Appointment dequeue() {
        if (front == null) return null;
        Appointment temp = front.data;
        front = front.next;
        if (front == null) rear = null;
        count--;
        return temp;
    }

    public Appointment peek() {
        return (front != null) ? front.data : null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public boolean hasActiveToken(String patientId) {
        AppointmentNode temp = front;
        while (temp != null) {
            if (temp.data.getPatientId().equalsIgnoreCase(patientId) && 
               !temp.data.getStatus().equals("Completed")) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public Appointment findByPatientId(String patientId) {
        AppointmentNode temp = front;
        while (temp != null) {
            if (temp.data.getPatientId().equalsIgnoreCase(patientId)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public Appointment findByAppointmentId(String apptId) {
        AppointmentNode temp = front;
        while (temp != null) {
            if (temp.data.getAppointmentId().equalsIgnoreCase(apptId)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("Waiting queue is empty.");
            return;
        }
        AppointmentNode temp = front;
        while (temp != null) {
            temp.data.displayAppointment();
            temp = temp.next;
        }
    }

    public int getCount() { return count; }
}

class CustomStack {
    private AppointmentNode top;
    private int count = 0;

    public void push(Appointment appointment) {
        AppointmentNode newNode = new AppointmentNode(appointment);
        newNode.next = top;
        top = newNode;
        count++;
    }

    public Appointment findByAppointmentId(String apptId) {
        AppointmentNode temp = top;
        while (temp != null) {
            if (temp.data.getAppointmentId().equalsIgnoreCase(apptId)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public Appointment findByPatientId(String patientId) {
        AppointmentNode temp = top;
        while (temp != null) {
            if (temp.data.getPatientId().equalsIgnoreCase(patientId)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public void displayHistory() {
        if (top == null) {
            System.out.println("No consultation history found.");
            return;
        }
        AppointmentNode temp = top;
        while (temp != null) {
            temp.data.displayAppointment();
            temp = temp.next;
        }
    }

    public int getCount() { return count; }
}


public class PatientManagerApp {
    private static CustomLinkedList patientList = new CustomLinkedList();
    private static List<Doctor> doctorList = new ArrayList<>();
    private static CustomQueue waitingQueue = new CustomQueue();
    private static CustomStack consultationStack = new CustomStack();

    private static int tokenCounter = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== BATCH 3: HOSPITAL PATIENT & APPOINTMENT MANAGER ===");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient Record");
            System.out.println("5. Add Doctor Information");
            System.out.println("6. Display Doctors");
            System.out.println("7. Book Appointment & Generate Token");
            System.out.println("8. View & Consult Next Patient (FIFO)");
            System.out.println("9. Search Appointments (ID / Patient ID / Doctor ID / Status)");
            System.out.println("10. Display Daily Summary / Totals");
            System.out.println("11. View Completed Consultations (Stack History)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                choice = -1;
            }

            switch (choice) {
                case 1: registerPatient(); break;
                case 2: patientList.displayAll(); break;
                case 3: searchPatient(); break;
                case 4: deletePatient(); break;
                case 5: addDoctor(); break;
                case 6: displayDoctors(); break;
                case 7: bookAppointment(); break;
                case 8: consultNextPatient(); break;
                case 9: searchAppointments(); break;
                case 10: displaySummary(); break;
                case 11: consultationStack.displayHistory(); break;
                case 0: System.out.println("Exiting system... Stay healthy!"); break;
                default: System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 0);
    }


    private static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty() || patientList.find(id) != null) {
            System.out.println("Error: Duplicate or blank Patient ID!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age: ");
        int age;
        try {
            age = Integer.parseInt(scanner.nextLine());
            if (age <= 0 || age > 120) {
                System.out.println("Error: Age must be a sensible positive number.");
                return;
            }
        } catch (Exception e) {
            System.out.println("Error: Invalid age format.");
            return;
        }

        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine().trim();
        if (contact.isEmpty()) {
            System.out.println("Error: Contact number cannot be blank.");
            return;
        }

        System.out.print("Enter Chief Complaint: ");
        String complaint = scanner.nextLine().trim();

        System.out.print("Enter Blood Group: ");
        String bloodGroup = scanner.nextLine().trim();

        Patient p = new Patient(id, name, age, contact, complaint, bloodGroup);
        patientList.insert(p);
        p.registerPatient();
    }

    private static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine().trim();
        Patient p = patientList.find(id);
        if (p != null) {
            p.displayDetails();
        } else {
            System.out.println("Error: Patient record not found.");
        }
    }

    private static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine().trim();
        if (patientList.delete(id)) {
            System.out.println("Patient record deleted successfully.");
        } else {
            System.out.println("Error: Patient record not found.");
        }
    }

    private static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        String docId = scanner.nextLine().trim();
        if (docId.isEmpty() || findDoctor(docId) != null) {
            System.out.println("Error: Duplicate or blank Doctor ID!");
            return;
        }

        System.out.print("Enter Person/Staff ID: ");
        String personId = scanner.nextLine().trim();

        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine().trim();

        System.out.print("Enter Specialization: ");
        String spec = scanner.nextLine().trim();

        doctorList.add(new Doctor(personId, name, age, contact, docId, spec));
        System.out.println("Doctor added successfully.");
    }

    private static void displayDoctors() {
        if (doctorList.isEmpty()) {
            System.out.println("No doctor records found.");
            return;
        }
        for (Doctor d : doctorList) {
            d.displayDetails();
        }
    }

    private static void bookAppointment() {
        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine().trim();

        if (patientList.find(patientId) == null) {
            System.out.println("Error: Cannot issue token to an unregistered patient!");
            return;
        }

        if (waitingQueue.hasActiveToken(patientId)) {
            System.out.println("Error: Multiple active tokens for the same patient are not allowed.");
            return;
        }

        System.out.print("Enter Doctor ID: ");
        String docId = scanner.nextLine().trim();
        Doctor doc = findDoctor(docId);

        if (doc == null) {
            System.out.println("Error: Doctor not found.");
            return;
        }

        if (!doc.isAvailable()) {
            System.out.println("Error: Cannot assign appointment to an unavailable doctor.");
            return;
        }

        System.out.print("Enter Appointment ID: ");
        String apptId = scanner.nextLine().trim();
        if (waitingQueue.findByAppointmentId(apptId) != null || consultationStack.findByAppointmentId(apptId) != null) {
            System.out.println("Error: Duplicate Appointment ID!");
            return;
        }

        int assignedToken = tokenCounter++;
        Appointment appt = new Appointment(apptId, patientId, docId, assignedToken);
        waitingQueue.enqueue(appt);

        System.out.println("Appointment booked successfully!");
        System.out.println("Generated Sequential Token Number: " + assignedToken);
    }

    private static void consultNextPatient() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Informative Notice: Waiting queue is empty. No patients to consult.");
            return;
        }

        Appointment appt = waitingQueue.dequeue();
        Doctor doc = findDoctor(appt.getDoctorId());

        if (doc != null) {
            doc.consultPatient(appt);
        }

        appt.updateStatus("Completed");
        consultationStack.push(appt);

        System.out.println("Consultation completed for Token #" + appt.getTokenNumber() + ". Moved to consultation history stack.");
    }

    private static void searchAppointments() {
        System.out.println("Search by: 1. Appointment ID | 2. Patient ID | 3. Doctor ID | 4. Status");
        int option = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Search Term: ");
        String query = scanner.nextLine().trim();

        boolean found = false;

        System.out.println("\n--- Search Results ---");
        
        if (option == 1) {
            Appointment a = waitingQueue.findByAppointmentId(query);
            if (a != null) { a.displayAppointment(); found = true; }
            Appointment s = consultationStack.findByAppointmentId(query);
            if (s != null) { s.displayAppointment(); found = true; }
        } else if (option == 2) {
            Appointment a = waitingQueue.findByPatientId(query);
            if (a != null) { a.displayAppointment(); found = true; }
            Appointment s = consultationStack.findByPatientId(query);
            if (s != null) { s.displayAppointment(); found = true; }
        }
        
        if (!found) {
            System.out.println("No matching appointment records found.");
        }
    }

    private static void displaySummary() {
        System.out.println("\n=========================================");
        System.out.println("         DAILY SYSTEM SUMMARY            ");
        System.out.println("=========================================");
        System.out.println("Total Registered Patients : " + patientList.getCount());
        System.out.println("Patients Currently Waiting : " + waitingQueue.getCount());
        System.out.println("Completed Consultations   : " + consultationStack.getCount());
        System.out.println("=========================================");
    }

    private static Doctor findDoctor(String docId) {
        for (Doctor d : doctorList) {
            if (d.getDoctorId().equalsIgnoreCase(docId)) return d;
        }
        return null;
    }
}