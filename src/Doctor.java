public class Doctor extends Person {
    private String specialization = "Not assigned";
    private double salary;
    public Doctor() { super(); }
    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age); setSpecialization(specialization); setSalary(salary);
    }
    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }
    public void setSpecialization(String value) { if (value != null && !value.isBlank()) specialization = value.trim(); }
    public void setSalary(double value) { if (Double.isFinite(value) && value >= 0) salary = value; }
    @Override public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() {
        return "Doctor{id=" + id + ", name=" + getName() + ", age=" + getAge()
            + ", specialization=" + specialization + ", salary=" + salary + "}";
    }
}
