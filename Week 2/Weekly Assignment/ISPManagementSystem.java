import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

enum EmployeeCategory {
    INTERN,
    DEVELOPER,
    MANAGER,
    HR
}

class InvalidPlanException extends Exception {
    public InvalidPlanException(String message) {
        super(message);
    }
}

class User {
    private int userId;
    private String name;
    private String email;

    public User(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "User={" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                "}";
    }
}

class Plan {
    private int planId;
    private String planName;
    private double price;

    public Plan(int planId, String planName, double price) {
        this.planId = planId;
        this.planName = planName;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Plan{" +
                "planId=" + planId +
                ", plan name='" + planName + '\'' +
                ", plan price='" + price + '\'' +
                "}";
    }
}

class Employees {
    private int empId;
    private String name;
    private double salary;
    private EmployeeCategory category;

    public Employees(int empId, String name, double salary, EmployeeCategory category) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empid=" + empId +
                ", name='" + name + '\'' +
                ", salary='" + salary + '\'' +
                ", category='" + category + '\'' +
                "}";
    }
}

class ManagementSystem {
    List<User> users = new ArrayList<>();
    List<Employees> employees = new ArrayList<>();
    List<Plan> plans = new ArrayList<>();

    public void addUser(User user) {
        if (user == null) {
            throw new NullPointerException("User object cannot be null");
        }
        users.add(user);
        System.out.println("User added successfully");
    }

    public void addEmployee(Employees employee) {
        employees.add(employee);
        System.out.println("Employee added successfully");
    }

    public void addPlan(Plan plan) throws InvalidPlanException {
        if (plan.getPrice() <= 0) {
            throw new InvalidPlanException("Plan price must be greater than 0");
        }
        plans.add(plan);
        System.out.println("Plan added successfully");
    }

    public void readFile() throws IOException {
        FileReader file = new FileReader("test.txt");
        System.out.println("File opened successfully");
    }

    public void method1() throws IOException {
        method2();
    }

    public void method2() throws IOException {
        method3();
    }

    public void method3() throws IOException {
        readFile();
    }
}

public class ISPManagementSystem {
    public static void main(String[] args) {
        ManagementSystem system = new ManagementSystem();

        try {
            User u1 = new User(1, "Himani", "himani@gmail.com");
            system.addUser(u1);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        try {
            Plan p1 = new Plan(1, "Premium", -999);
            system.addPlan(p1);
        } catch (InvalidPlanException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        try {
            system.method1();
        } catch (IOException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        }
    }
}
