package com.example.employeemanager.service;

import java.util.List;

import com.example.employeemanager.model.Employee;
import com.example.employeemanager.repository.EmployeeRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private final EmployeeRepository employees;

    public EmployeeService(EmployeeRepository employees) {
        this.employees = employees;
    }

    public List<Employee> listEmployees() {
        return employees.findAll(Sort.by("id"));
    }

    public Employee findEmployee(long id) {
        return employees.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    public boolean emailInUse(String email) {
        return employees.existsByEmail(email);
    }

    public boolean emailInUseByAnotherEmployee(String email, long id) {
        return employees.existsByEmailAndIdNot(email, id);
    }

    public void createEmployee(Employee employee) {
        employees.save(employee);
    }

    @Transactional
    public void updateEmployee(long id, Employee changes) {
        Employee employee = findEmployee(id);
        employee.setFullName(changes.getFullName());
        employee.setEmail(changes.getEmail());
        employee.setPhone(changes.getPhone());
        employee.setDepartment(changes.getDepartment());
        employee.setSalary(changes.getSalary());
        employees.save(employee);
    }

    public void deleteEmployee(long id) {
        employees.deleteById(id);
    }
}
