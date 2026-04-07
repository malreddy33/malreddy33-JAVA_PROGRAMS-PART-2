import java.util.*;

class Employee {
    private int id;
    private String name;
    private String position;
    private double salary;

    public Employee(int id, String name, String position, double salary) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Position: " + position + ", Salary: " + salary;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Employees list is empty");
            System.out.println("1. Add employee");
            System.out.println("2. View employees");
            System.out.println("3. Update employee");
            System.out.println("4. Delete employee");
            System.out.println("5. Exit");
            System.out.print("Enter option: ");

            int option = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (option) {
                case 1:
                    // Add employee
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter position: ");
                    String position = sc.nextLine();
                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    employees.add(new Employee(id, name, position, salary));
                    System.out.println("Employee added successfully.");
                    break;

                case 2:
                    // View employees
                    if (employees.isEmpty()) {
                        System.out.println("No employees to display.");
                    } else {
                        for (Employee e : employees) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 3:
                    // Update employee
                    System.out.print("Enter id to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    boolean found = false;
                    for (Employee e : employees) {
                        if (e.getId() == updateId) {
                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();
                            System.out.print("Enter new position: ");
                            String newPosition = sc.nextLine();
                            System.out.print("Enter new salary: ");
                            double newSalary = sc.nextDouble();
                            sc.nextLine();
                            e.setName(newName);
                            e.setPosition(newPosition);
                            e.setSalary(newSalary);
                            found = true;
                            System.out.println("Employee updated successfully.");
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    // Delete employee
                    System.out.print("Enter id to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    boolean removed = employees.removeIf(e -> e.getId() == deleteId);
                    if (removed) {
                        System.out.println("Employee deleted successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 5:
                    // Exit
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println(); // Add a blank line for better readability
        }
    }
}