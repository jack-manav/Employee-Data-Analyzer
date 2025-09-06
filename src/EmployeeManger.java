

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeManger {
    private Map<Integer , Employee> employeeData;

    public EmployeeManger(){
        this.employeeData = new HashMap<>();
    }
    public void addEmployee(Employee employee){
        employeeData.put(employee.getId(),employee);
    }
    public Optional<Employee> getEmployeeByID(int id){
        return Optional.ofNullable(employeeData.get(id));
    }
    public List<Employee> getAllEmployee(){
        return new ArrayList<>(employeeData.values());
    }
    public List<Employee> filterEmployeeBySalary(Double minSalary){
        return employeeData.values().stream()
                .filter(employee -> employee.getSalary().orElse(0.0) >=
                minSalary).collect(Collectors.toList());

    }
    public List<Employee> sortEmployeeBySalary(){
        return employeeData.values().stream()
                .sorted(Comparator.comparingDouble(e -> e.getSalary().orElse(0.0))).
                               collect(Collectors.toList());
    }
}
