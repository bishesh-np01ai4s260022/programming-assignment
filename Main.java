class Person {
    String name;
    int age;
    
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    static String collegeName = "ABC College";
}
class Staff extends Person {
    double workingHours;
    double ratePerHour;
    Staff(String name, int age, double workingHours, double ratPerHour) {
        super(name, age);
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }
    double calculateSalary() {
        return workingHours * ratePerHour;
    }
}
class Teacher extends Person {
    double monthlySalary;
    
    Teacher(String name, int age, double monthlySalary) {
        super(name, age);
        this.monthlySalary = monthlySalary;
    }
    
    double calculateAnnualSalary() {
        return monthlySalary * 12;
    }
}
public class Main {
    public static void main(String[] args) {
    Teacher t1 = new Teacher("Ram", 35, 50000);
    Staff s1 = new Staff("Sita", 28, 160, 200);
    System.out.println("College Name: " + Person.collegeName);
    System.out.println("Teacher Annual Salary: " + t1.calculateAnnualSalary());
    System.out.println("Staff Monthly Salary: " + s1.calculateSalary())
    
    }
}