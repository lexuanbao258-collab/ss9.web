package com.example.hrm.service;

import com.example.hrm.dto.EmployeeCreateDTO;
import com.example.hrm.dto.EmployeeResponseDTO;
import com.example.hrm.entity.Department;
import com.example.hrm.entity.Employee;
import com.example.hrm.exception.DuplicateResourceException;
import com.example.hrm.exception.ResourceNotFoundException;
import com.example.hrm.repository.DepartmentRepository;
import com.example.hrm.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository
    ) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public EmployeeResponseDTO createEmployee(EmployeeCreateDTO dto) {
        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Phòng ban không tồn tại"
                ));

        String normalizedEmail = dto.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (employeeRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new DuplicateResourceException(
                    "Email đã được sử dụng"
            );
        }

        Employee employee = new Employee();
        employee.setFullName(dto.getFullName());
        employee.setEmail(normalizedEmail);
        employee.setPhone(dto.getPhone());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        return new EmployeeResponseDTO(
                savedEmployee.getId(),
                savedEmployee.getFullName(),
                savedEmployee.getEmail(),
                savedEmployee.getPhone(),
                savedEmployee.getSalary(),
                savedEmployee.getDepartment().getId(),
                savedEmployee.getDepartment().getName()
        );
    }
}
