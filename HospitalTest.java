class Patient {
    String patientName;
    int age;
    int daysAdmitted;
    double dailyCharge;
    Patient(String patientName, int age, int daysAdmitted, double dailyCharge) {
        this.patientName = patientName;
        this.age = age;
        this.daysAdmitted = daysAdmitted;
        this.dailyCharge = dailyCharge;   
    }
    double calculateTotalBill() {
        double total = daysAdmitted * dailyCharge;
        if (daysAdmitted > 7) {
            total = total - (0.10 * total);
        }
        return total;
    }
    void displayDetails() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Daily Charge: " + dailyCharge);
        System.out.printf("Total Bill: %.2f\n", calculateTotalBill());
        System.out.println();
        
    }
}
public class HospitalTest {
    public static void main(String[] args) {
    Patient p1 = new Patient("Aarav", 25, 5, 1200.0);
    Patient p2 = new Patient("Sita", 40, 10, 1500.0);
    p1.displayDetails();
    p2.displayDetails();
    }
}
