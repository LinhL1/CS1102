public class Main {
    public static void main(String[] args) {
        FullTimeEmployee employee1 = new FullTimeEmployee("Julia", 10000.0);
        PartTimeEmployee employee2 = new PartTimeEmployee("Carl", 18.0, 40);

        employee1.displayPay();
        employee2.displayPay();
    }
}

// superclass
public class Employee1{
    private String name;

    public Employee1(String n) {
        name = n;
    }

    public void displayPay() {
        System.out.println("Pay info not available.");
    }
}

// subclass: part-time employee
public class PartTimeEmployee extends Employee1{
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked) {
        super(name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public void displayPay() {
        double pay = hourlyRate * hoursWorked;
        System.out.println("Part-Time Employee Pay: $" + pay);
    }
}


// subclass: full-time employee
public class FullTimeEmployee extends Employee1{
    private double annualSalary;

    public FullTimeEmployee(String name, double salary) {
        super(name);
        this.annualSalary = salary;
    }

    @Override
    public void displayPay() {
        System.out.println("Full-Time Employee Pay: $" + annualSalary);
    }


}
