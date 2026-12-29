public class Patient extends Person implements Billable {
    private String diagnosis = "Not assigned";
    private double outstandingBalance;
    public Patient() { super(); }
    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age); setDiagnosis(diagnosis);
        if (Double.isFinite(balance) && balance >= 0) outstandingBalance = balance;
    }
    public String getDiagnosis() { return diagnosis; }
    public double getOutstandingBalance() { return outstandingBalance; }
    public void setDiagnosis(String value) { if (value != null && !value.isBlank()) diagnosis = value.trim(); }
    private boolean validAmount(double amount) { return Double.isFinite(amount) && amount > 0; }
    @Override public boolean addCharge(double amount) {
        if (!validAmount(amount) || !Double.isFinite(outstandingBalance + amount)) return false;
        outstandingBalance += amount; return true;
    }
    @Override public boolean payBill(double amount) {
        if (!validAmount(amount) || amount > outstandingBalance) return false;
        outstandingBalance -= amount; return true;
    }
    @Override public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() {
        return "Patient{id=" + id + ", name=" + getName() + ", age=" + getAge()
            + ", diagnosis=" + diagnosis + ", balance=" + outstandingBalance + "}";
    }
}
