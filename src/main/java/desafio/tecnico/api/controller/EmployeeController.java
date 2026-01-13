package desafio.tecnico.api.controller;
import desafio.tecnico.api.model.Employee;
import desafio.tecnico.service.InterEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

    private final InterEmployeeService employeeService;

    @Operation(summary = "Devuelve una lista de todos los empleados")
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();

        //En caso de que la lista venga vacia, retornamos el error
        if (employees.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontraron datos");
        }

        return ResponseEntity.ok(employees);
    }

    @Operation(summary = "Devuelve un empleado dado el ID")
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@Parameter(description = "ID del empleado") @PathVariable Long id){
        //En caso de que no encontremos el empleado con ese id, retornamos el error
        Employee employee = employeeService.getEmployeeById(id)
                .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "El ID ingresado no corresponde a ningun empleado")
            );
        
        return ResponseEntity.ok(employee);
    }

    @Operation(summary = "Devuelve todos los empleados de un puesto dado")
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> getEmployeesByPuesto(@Parameter(description = "Puesto del empleado") @RequestParam String puesto){
        List<Employee> employees =  employeeService.getEmployeesByPuesto(puesto);

        //En caso de que no hayan empleados con el puesto dado, retornamos el error
        if (employees.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontraron empleados para el puesto: " + puesto);
        }

        return ResponseEntity.ok(employees);
    
    }

    @Operation(summary = "Crea un empleado")
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody @Valid Employee employee) {
        Employee new_employee = employeeService.saveEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(new_employee);
    }
}