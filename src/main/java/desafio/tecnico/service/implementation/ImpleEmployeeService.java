package desafio.tecnico.service.implementation;

import desafio.tecnico.api.model.Employee;
import desafio.tecnico.repository.EmployeeRepository;
import desafio.tecnico.service.InterEmployeeService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImpleEmployeeService implements InterEmployeeService {

    private final EmployeeRepository employeeRepository;

    public Optional<Employee> getEmployeeById(Long id) {
        //Devolvemos el empleado al que corresponda el id
        return employeeRepository.findById(id);
    }

    public List<Employee> getEmployeesByPuesto(String puesto) {
        //Devolvemos todos los empleados que tengan asigado el puesto dado
        return employeeRepository.findByPuestoContainingIgnoreCase(puesto);
        
    }

    public List<Employee> getAllEmployees() {
        //Devolvemos todos los empleados
        return employeeRepository.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        //Guaradamos el empleado
        return employeeRepository.save(employee);

    }
}