import java.util.Optional;

public class EmployeeProcessor extends Thread {
    private EmployeeManger employeeManger;
    private int employeeId;

    public EmployeeProcessor(EmployeeManger employeeManger, int employeeId) {
        this.employeeManger = employeeManger;
        this.employeeId = employeeId;
    }
    @Override
    public void run(){
        try {
            Optional<Employee> employee =
                    employeeManger.getEmployeeByID(employeeId);
                    employee.ifPresentOrElse(
                            emp -> System.out.println("Processing employee: "+emp),
                            () -> System.out.println("Employee with Id "+ employeeId+" Not found")
                    );
        }catch (Exception e){
            System.out.println("Error processing the data "+ e.getMessage());
        }
    }
}
