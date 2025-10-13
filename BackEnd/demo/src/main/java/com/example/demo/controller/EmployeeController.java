package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        Employee existing = service.getEmployeeById(id);
        if (existing != null) {
            employee.setEmpId(id);
            return service.saveEmployee(employee);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
    }

    @GetMapping("/export")
    public ResponseEntity<String> exportEmployees() {
        List<Employee> employees = service.getAllEmployees();

        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);

        // CSV headers
        pw.println("Employee Name,Email,Phone Number,Hire Date,Job Title,Department ID,Manager ID,Salary,Status");

        for (Employee e : employees) {
            pw.printf("%s,%s,%s,%s,%s,%s,%s,%s,%s\n",
                    e.getEmployeeName(), e.getEmail(), e.getPhoneNumber(),
                    e.getHireDate(), e.getJobTitle(), e.getDepartmentId(),
                    e.getManagerId(), e.getSalary(), e.getStatus());
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=employees.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(sw.toString());
    }
}
