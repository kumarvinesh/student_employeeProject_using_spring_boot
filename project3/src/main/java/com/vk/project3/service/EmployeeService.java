package com.vk.project3.service;

import com.vk.project3.dto.EmployeeReq;
import com.vk.project3.dto.EmployeeResponse;
import com.vk.project3.model.Department;
import com.vk.project3.model.Employee;
import com.vk.project3.repo.DepartmentRepo;
import com.vk.project3.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService implements Emp {

    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private DepartmentRepo departmentRepo;

   @Override
    public void addEmployee(EmployeeReq employeeReq) {
        Employee employee = new Employee();

        employee.setEmpName(employeeReq.getEmpName());
        employee.setEmpAge(employeeReq.getEmpAge());
        employee.setEmpCity(employeeReq.getEmpCity());
        employee.setEmpDesignation(employeeReq.getEmpDesignation());
        employee.setEmpPhone(employeeReq.getEmpPhone());
        employee.setEmpEmail(employeeReq.getEmpEmail());
        employee.setEmpSalary(employeeReq.getEmpSalary());
        Department department = departmentRepo.findById(employeeReq.getDeptId()).orElseThrow(() -> new RuntimeException("Department not found"));
        employee.setDepartment(department);
        employeeRepo.save(employee);

    }
    @Override
    public List<EmployeeResponse> viewAllEmployees() {
        List<Employee> employee = employeeRepo.findAll();

        return employee.stream().map(emp ->
                new EmployeeResponse(
                        emp.getEmpId(), emp.getEmpName(), emp.getEmpDesignation())).collect(Collectors.toList());

    }
   @Override
    public Optional<EmployeeResponse> viewEmployeeById(int id) {
        Optional<Employee> employee = employeeRepo.findById(id);

       return employee.map(
               emp -> new EmployeeResponse(
                       emp.getEmpId(), emp.getEmpName(),  emp.getEmpDesignation()));
    }
@Override
    public void updateEmployee(int id, EmployeeReq employeeReq) {
        Optional<Employee> employee = employeeRepo.findById(id);

        if (employee.isPresent()){
            Employee emp = employee.get();

            emp.setEmpName(employeeReq.getEmpName());
            emp.setEmpAge(employeeReq.getEmpAge());
            emp.setEmpDesignation(employeeReq.getEmpDesignation());
            emp.setEmpPhone(employeeReq.getEmpPhone());
            emp.setEmpEmail(employeeReq.getEmpEmail());
            emp.setEmpSalary(employeeReq.getEmpSalary());
            emp.setEmpCity(employeeReq.getEmpCity());
            employeeRepo.save(emp);
        }
    }

@Override
    public void deleteEmployee(int id) {
        Optional<Employee> employee = employeeRepo.findById(id);

        if (employee.isPresent()){
            employeeRepo.deleteById(id);
        }
        else {
            throw new RuntimeException("Employee not found");
        }
    }
}
