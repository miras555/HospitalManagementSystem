import java.io.*;
import java.util.*;
public class HospitalTests {
    private static int count;
    private static void check(boolean ok, String title) {
        if (!ok) throw new AssertionError(title);
        System.out.println("PASS: " + title); count++;
    }
    public static void main(String[] args) {
        Patient p = new Patient("Ali", 30, "Flu", 5000);
        Doctor d = new Doctor("Sara", 40, "General", 600000);
        Patient empty = new Patient(); Doctor emptyD = new Doctor();
        check(new HashSet<>(Arrays.asList(p.getId(), d.getId(), empty.getId(), emptyD.getId())).size()==4, "Unique IDs across subclasses and constructors");
        Patient bad = new Patient(null, 121, " ", Double.NaN);
        Doctor badD = new Doctor("", -1, null, Double.POSITIVE_INFINITY);
        check(bad.getName().equals("Unknown") && bad.getAge()==0 && bad.getDiagnosis().equals("Not assigned") && bad.getOutstandingBalance()==0 && badD.getSalary()==0 && badD.getSpecialization().equals("Not assigned"), "Invalid constructors use safe defaults");
        p.setName(" "); p.setAge(-1); p.setDiagnosis(null); d.setSalary(-1); d.setSpecialization(" ");
        check(p.getName().equals("Ali") && p.getAge()==30 && p.getDiagnosis().equals("Flu") && d.getSalary()==600000 && d.getSpecialization().equals("General"), "Invalid setters preserve existing values");
        check(p.addCharge(2000) && p.getOutstandingBalance()==7000, "Charge 2000: 5000 -> 7000");
        check(p.payBill(3000) && p.getOutstandingBalance()==4000, "Pay 3000: 7000 -> 4000");
        check(!p.payBill(5000) && p.getOutstandingBalance()==4000, "Overpayment rejected without mutation");
        for (double value : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
            check(!p.addCharge(value) && !p.payBill(value) && p.getOutstandingBalance()==4000, "Invalid billing amount rejected: " + value);
        Patient huge = new Patient("Test", 20, "Test", Double.MAX_VALUE);
        check(!huge.addCharge(Double.MAX_VALUE) && huge.getOutstandingBalance()==Double.MAX_VALUE, "Charge overflow rejected");
        Appointment a = new Appointment(p,d,"2027-01-01","09:00","101");
        d.setSpecialization("Cardiology");
        check(a.getPatient()==p && a.getDoctor()==d && a.getDoctor().getSpecialization().equals("Cardiology"), "Appointment retains shared references and sees doctor update");
        Appointment b = new Appointment(p,d," ",null,"");
        check(a.getDetails()!=b.getDetails() && b.getDetails().getRoom().equals("Not assigned"), "Composition owns distinct validated details");
        Doctor[] input={d}; Department dep=new Department("Care", input); input[0]=null; Doctor[] output=dep.getDoctors(); output[0]=null;
        check(dep.getDoctors()[0]==d, "Aggregation retains doctor identity and protects array");
        PrintStream original=System.out; ByteArrayOutputStream bytes=new ByteArrayOutputStream();
        System.setOut(new PrintStream(bytes)); dep.displayInfo(); a.displayInfo(); System.setOut(original);
        check(bytes.toString().contains("Cardiology") && bytes.toString().contains("room=101") && bytes.toString().contains("Care"), "Relationship displays contain linked objects and owned details");
        check(p instanceof Billable && p.toString().contains("Patient") && d.toString().contains("Doctor"), "Interface and overridden Object method");
        System.out.println("All " + count + " domain checks passed.");
    }
}
