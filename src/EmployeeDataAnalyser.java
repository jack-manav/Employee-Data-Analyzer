import java.util.List;

public class EmployeeDataAnalyser {
    public static void main(String[] args) {

      EmployeeManger employeeManger = new EmployeeManger();
        employeeManger.addEmployee(new Employee(1,"emp1","Engineering", 7550.0));
        employeeManger.addEmployee(new Employee(2,"emp2","Marketing", 8000.0));
        employeeManger.addEmployee(new Employee(3,"emp3","Engineering", 6000.0));
        employeeManger.addEmployee(new Employee(4,"emp4","HR", 5500.0));

        Thread processor1 = new EmployeeProcessor(employeeManger,1);
        Thread processor2 = new EmployeeProcessor(employeeManger,2);
        Thread processor3 = new EmployeeProcessor(employeeManger,5);

        processor1.start();
        processor2.start();
        processor3.start();

        try {
            processor1.join();
            processor2.join();
            processor3.join();

        }catch (InterruptedException e){
            System.out.println("Error waiting for thread completion: " + e.getMessage());
        }

        System.out.println("\nEmployee with salary >= 7000:");
        List<Employee> highEarners = employeeManger.filterEmployeeBySalary(7000.0);
        highEarners.forEach(System.out::println);

        System.out.println("\nEmployee Sorted by salary ");
        List<Employee> sortedEmp = employeeManger.sortEmployeeBySalary();
        sortedEmp.forEach(System.out::println);
    }


}
