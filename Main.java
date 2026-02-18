import java.util.ArrayList;

abstract class Employee{
    private String Name;
    private int id;

    public Employee(String name, int id) {
        Name = name;
        this.id = id;
    }

    public String getName(){
        return Name;
    }
    public int getId(){
        return  id;
    }

    abstract public double calculateSalary();

    @Override
    public String toString(){
        return "Employee[Name= "+Name+", ID= "+id+", Salary= "+calculateSalary()+"]";
    }
}

class FullTimeEmployee extends Employee{
    private double monthlySalary;

    public FullTimeEmployee(String name, int id,double monthlySalary) {
        super(name,id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate*hoursWorked;
    }
}

class PayrollSystem{
    public ArrayList<Employee> employeeList;

    public PayrollSystem() {
        employeeList = new ArrayList<>();
    }

    public void addEmployee(Employee employee){
        employeeList.add(employee);
    }

    public void removeEmployee(int id){
        Employee employeeToRemove = null;
        for (Employee i :employeeList){
           if(i.getId()==id) {
               employeeToRemove=i;
               break;
           }
        }
        if (employeeToRemove!=null){
            employeeList.remove(employeeToRemove);
        }
    }

    public void displayAllEmployee(){
        for(Employee employee:employeeList){
            System.out.println(employee);
        }
    }

    public void displayEmployee(int id){
        Employee employeeToDisplay = null;
        for (Employee employee:employeeList){
            if (employee.getId()==id){
               employeeToDisplay =employee;
               break;
            }
        }
        if (employeeToDisplay !=null){
            System.out.println(employeeToDisplay);
        }
    }
}

public class Main {
    static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("Rohan",1,20000.0);
        PartTimeEmployee emp2 = new PartTimeEmployee("Rafia",2,3,25000.0);
        PartTimeEmployee emp3 = new PartTimeEmployee("Rishab",3,2,15000.0);

        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        payrollSystem.addEmployee(emp3);

        System.out.println("Initial Employee Details: ");
        payrollSystem.displayAllEmployee();

        System.out.println("Removing Employee: ");
        payrollSystem.removeEmployee(3);

        System.out.println("Give this Employee Details : ");
        payrollSystem.displayEmployee(2);

        System.out.println("Remaining Employees: ");
        payrollSystem.displayAllEmployee();
 }
}