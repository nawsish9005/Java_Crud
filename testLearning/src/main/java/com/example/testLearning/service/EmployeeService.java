package com.example.testLearning.service;

import com.example.testLearning.model.Employee;
import com.example.testLearning.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public Employee saveEmployee(Employee employee){
        return employeeRepo.save(employee);
    }

    public Employee getEmployee(Long id){
     return employeeRepo.findById(id).orElse(null);
    }

    public List<Employee> getAllEmployee(){
        return employeeRepo.findAll();
    }

    public void deleteEmployee(Long id){
        employeeRepo.deleteById(id);
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existing = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existing.setFullName(updatedEmployee.getFullName());
        existing.setEmpEmail(updatedEmployee.getEmpEmail());

        return employeeRepo.save(existing);
    }

}
