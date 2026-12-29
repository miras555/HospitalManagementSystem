import java.util.Locale;
import java.util.Scanner;

public class Main {
    private final Patient[] patients;
    private final Doctor[] doctors;
    private final Department[] departments;
    private final Appointment[] appointments;
    private final Person[] people;
    public Main() {
        Patient p = new Patient(); p.setName("Amina Bek"); p.setAge(28); p.setDiagnosis("Migraine");
        patients = new Patient[]{new Patient("Ali Nur", 35, "Flu", 5000), p,
            new Patient("Dana Askar", 42, "Hypertension", 12000)};
        Doctor d = new Doctor(); d.setName("Timur Omar"); d.setAge(39); d.setSpecialization("Neurology"); d.setSalary(700000);
        doctors = new Doctor[]{new Doctor("Sara Khan", 45, "General medicine", 650000), d,
            new Doctor("Murat Aman", 50, "Cardiology", 800000)};
        departments = new Department[]{new Department("Outpatient", new Doctor[]{doctors[0], doctors[1]}),
            new Department("Cardiology", new Doctor[]{doctors[2]})};
        appointments = new Appointment[]{new Appointment(patients[0], doctors[0], "2027-01-05", "09:00", "101"),
            new Appointment(patients[1], doctors[1], "2027-01-05", "10:00", "102"),
            new Appointment(patients[2], doctors[2], "2027-01-06", "11:00", "203")};
        people = new Person[]{patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
    }
    private Person find(int id) { for (Person p : people) if (p.getId() == id) return p; return null; }
    private static Integer readInt(Scanner s) {
        if (!s.hasNextLine()) return null;
        String line = s.nextLine();
        try (Scanner value = new Scanner(line)) {
            if (value.hasNextInt()) { int n = value.nextInt(); if (!value.hasNext()) return n; }
        }
        return null;
    }
    private static Double readAmount(Scanner s) {
        if (!s.hasNextLine()) return null;
        try (Scanner value = new Scanner(s.nextLine()).useLocale(Locale.US)) {
            if (value.hasNextDouble()) { double n = value.nextDouble(); if (!value.hasNext()) return n; }
        }
        return null;
    }
    public void run(Scanner s) {
        System.out.println("Hospital Management System - Yasin Khan");
        System.out.println("Polymorphism demonstration:");
        for (Person person : people) person.displayInfo();
        while (s.hasNextLine()) {
            System.out.println("1 Patients | 2 Doctors | 3 Departments | 4 Appointments | 5 Find person | 6 Add charge | 7 Pay bill | 8 Update specialization | 0 Exit");
            Integer choice = readInt(s);
            if (choice == null) { System.out.println("Invalid menu input"); continue; }
            if (choice == 0) { System.out.println("Goodbye"); return; }
            switch (choice) {
                case 1: for (Patient p : patients) p.displayInfo(); break;
                case 2: for (Doctor d : doctors) d.displayInfo(); break;
                case 3: for (Department d : departments) d.displayInfo(); break;
                case 4: for (Appointment a : appointments) a.displayInfo(); break;
                case 5: case 6: case 7: case 8:
                    System.out.println("Enter person ID:");
                    Integer id = readInt(s); Person person = id == null ? null : find(id);
                    if (person == null) { System.out.println("Unknown or invalid ID"); break; }
                    if (choice == 5) { person.displayInfo(); break; }
                    if (choice == 8) {
                        if (!(person instanceof Doctor)) { System.out.println("ID is not a doctor"); break; }
                        System.out.println("Enter specialization:");
                        String value = s.hasNextLine() ? s.nextLine() : "";
                        if (value.isBlank()) { System.out.println("Invalid specialization"); break; }
                        ((Doctor) person).setSpecialization(value); System.out.println("Specialization updated");
                    } else {
                        if (!(person instanceof Patient)) { System.out.println("ID is not a patient"); break; }
                        System.out.println("Enter amount:"); Double amount = readAmount(s);
                        Billable bill = (Patient) person;
                        boolean ok = amount != null && (choice == 6 ? bill.addCharge(amount) : bill.payBill(amount));
                        System.out.println(ok ? "Operation successful" : "Operation rejected; balance unchanged");
                        person.displayInfo();
                    }
                    break;
                default: System.out.println("Invalid menu input");
            }
        }
        System.out.println("Input closed");
    }
    public static void main(String[] args) { new Main().run(new Scanner(System.in)); }
}
