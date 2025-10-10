package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employee) {
        Optional<Employee> existing = repository.findById(id);
        if (existing.isPresent()) {
            Employee emp = existing.get();
            emp.setEmployeeName(employee.getEmployeeName());
            emp.setEmail(employee.getEmail());
            emp.setPhoneNumber(employee.getPhoneNumber());
            emp.setHireDate(employee.getHireDate());
            emp.setJobTitle(employee.getJobTitle());
            emp.setDepartmentId(employee.getDepartmentId());
            emp.setManagerId(employee.getManagerId());
            emp.setSalary(employee.getSalary());
            emp.setStatus(employee.getStatus());
            return repository.save(emp);
        } else {
            throw new RuntimeException("Employee not found with id " + id);
        }
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}
