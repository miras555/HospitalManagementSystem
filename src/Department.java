public class Department {
    private final String name;
    private final Doctor[] doctors;
    public Department(String name, Doctor[] doctors) {
        this.name = name == null || name.isBlank() ? "Not assigned" : name.trim();
        this.doctors = doctors == null ? new Doctor[0] : doctors.clone();
    }
    public String getName() { return name; }
    public Doctor[] getDoctors() { return doctors.clone(); }
    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) if (doctor != null) doctor.displayInfo();
    }
}
