package com.example.TCSEmployee.controller;

import com.example.TCSEmployee.DTO.EmployeeDTO;
import com.example.TCSEmployee.entity.TcsEmployee;
import com.example.TCSEmployee.service.TcsEmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("employee")
public class TcsEmployeeController {
    @Autowired
    TcsEmployeeService service;

    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return service.getEmployees();
    }

    @GetMapping("/{id}")
    public EmployeeDTO getById(@PathVariable long id) {
        return service.getEmployeeById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable long id) {
        service.deleteEmployeeById(id);
        return "Employee deleted: " + id;
    }
    @PostMapping
    public  EmployeeDTO create(@Valid @RequestBody EmployeeDTO dto) {
        return service.addEmployee(dto);
    }

    @PutMapping("/{id}")  // update by id
    public EmployeeDTO update(@Valid @RequestBody EmployeeDTO dto, @PathVariable long id) {
        return  service.updateBusById(id, dto);
    }
}
