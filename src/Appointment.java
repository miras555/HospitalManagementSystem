public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;
    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) throw new IllegalArgumentException("Existing patient and doctor are required");
        this.patient = patient; this.doctor = doctor;
        details = new AppointmentDetails(date, time, room);
    }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public AppointmentDetails getDetails() { return details; }
    public void displayInfo() {
        System.out.println("Appointment: " + details);
        patient.displayInfo(); doctor.displayInfo();
        System.out.println("Patient summary: " + patient.summary());
    }
}
