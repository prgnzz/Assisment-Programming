class Person {
    int id;
    String name;
    double basicSalary;
    static String collegeName = "sydney University of Technology";

    
    public Person(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateAnnualSalary() {
        return basicSalary * 12;
    }
}

class Teacher extends Person {
    String subject;
    double bonus;

    public Teacher(int id, String name, double basicSalary, String subject, double bonus) {
        super(id, name, basicSalary);
        this.subject = subject;
        this.bonus = bonus;
    }

    @Override
    public double calculateAnnualSalary() {
        return super.calculateAnnualSalary() + bonus;
    }
}

class Staff extends Person {
    int workingHours;
    double ratePerHour;

    public Staff(int id, String name, int workingHours, double ratePerHour) {
        super(id, name, 0); 
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }

    public double calculateSalary() {
        return workingHours * ratePerHour;
    }
}

public class SchoolApp {
    public static void main(String[] args) {
        Teacher teacher = new Teacher(501, "Mr. Sajan", 4000, "Cybersecurity", 2000);
        
        Staff staff = new Staff(901, "Samu rui", 160, 25.0);

        System.out.println("College: " + Person.collegeName);
        System.out.println("---------------------------");
        
        System.out.println("Teacher: " + teacher.name);
        System.out.println("Subject: " + teacher.subject);
        System.out.println("Total Annual Salary (inc. bonus): $" + teacher.calculateAnnualSalary());

        System.out.println("\nStaff: " + staff.name);
        System.out.println("Monthly Salary: $" + staff.calculateSalary());
    }
}