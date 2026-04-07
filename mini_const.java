import java.util.*;
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display() { System.out.println("ID: " + id + " | Name: " + name + " | Salary: " + salary); }
}

public class mini_const {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> list = new ArrayList<>();
        
        int choice = 0;

        do {  } while (choice != 5);
        sc.close();


    }
}  