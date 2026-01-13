package desafio.tecnico.service;

import desafio.tecnico.api.model.Employee;
import java.util.List;
import java.util.Optional;

public interface InterEmployeeService {
    Optional<Employee> getEmployeeById(Long id);
    List<Employee> getEmployeesByPuesto(String puesto);
    List<Employee> getAllEmployees();
    Employee saveEmployee(Employee employee); 
}