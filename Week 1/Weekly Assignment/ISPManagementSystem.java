import java.util.ArrayList;
import java.util.List;

enum EmployeeCategory {
   INTERN,
   DEVELOPER,
   MANAGER,
   HR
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
               ", salary='" + salary +'\'' +
               ", category='" + category + '\'' +
               "}";
   }
}

class ManagementSystem {
   List<User> users = new ArrayList<>();
   List<Employees> employees = new ArrayList<>();
   List<Plan> plans = new ArrayList<>();

   public void addUser(User user) {
       users.add(user);
       System.out.println("User added successfully");
   }

   public void addEmployee(Employees employee) {
       employees.add(employee);
       System.out.println("Employee added successfully");
   }

   public void addPlan(Plan plan) {
       plans.add(plan);
       System.out.println("Plan added successfully");
   }

   public void displayUsers() {
       System.out.println("\nUsers:");

       for(User user : users) {
           System.out.println(user);
       }
   }

   public void displayEmployees() {
       System.out.println("\nEmployees:");

       for(Employees employee : employees) {
           System.out.println(employee);
       }
   }

   public void displayPlans() {
       System.out.println("\nPlans:");

       for(Plan plan : plans) {
           System.out.println(plan);
       }
   }
}

public class ISPManagementSystem {
   public static void main(String[] args) {
       ManagementSystem system = new ManagementSystem();

       User u1 = new User(1, "Himani", "himani@gmail.com");
       User u2 = new User(2, "Manvendra", "manvendra@gmail.com");

       system.addUser(u1);
       system.addUser(u2);

       Plan p1 = new Plan(1, "Premium", 999);
       Plan p2 = new Plan(2, "Basic", 499);

       system.addPlan(p1);
       system.addPlan(p2);

       Employees emp1 = new Employees(101, "Megha", 15000, EmployeeCategory.INTERN);
       Employees emp2 = new Employees(102, "Nishant", 40000, EmployeeCategory.DEVELOPER);

       system.addEmployee(emp1);
       system.addEmployee(emp2);

       system.displayUsers();
       system.displayPlans();
       system.displayEmployees();
   }
}
