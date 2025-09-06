package com.example.TCSEmployee.service;

import com.example.TCSEmployee.DTO.EmployeeDTO;
import com.example.TCSEmployee.entity.TcsEmployee;
import com.example.TCSEmployee.exception.ResourceNotFoundException;
import com.example.TCSEmployee.repository.TcsEmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TcsEmployeeService {
  @Autowired
    TcsEmployeeRepository tcsEmployeeRepository;
    ModelMapper modelMapper;

    public TcsEmployeeService(TcsEmployeeRepository tcsEmployeeRepository, ModelMapper modelMapper) {
        this.tcsEmployeeRepository = tcsEmployeeRepository;
        this.modelMapper = modelMapper;
    }

   // get all employees as DTOs
   public List<EmployeeDTO> getEmployees() {
       return tcsEmployeeRepository.findAllEmployees()// findAll handle by jpaRepository
               .stream()
               .map(emp -> modelMapper.map(emp, EmployeeDTO.class))
               .toList();
   }

  public EmployeeDTO getEmployeeById(long id) {
        TcsEmployee  emp = tcsEmployeeRepository.findById(id)
        .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id "+id));
        //map entity to DTO
       return modelMapper.map(emp, EmployeeDTO.class);
  }
    public String deleteEmployeeById(long id) {
        TcsEmployee emp = tcsEmployeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
        tcsEmployeeRepository.delete(emp);
        return "Employee deleted: " + id;
    }
    public EmployeeDTO addEmployee(EmployeeDTO dto) {

        // coming object as dto and need to convert entity for database save after save then it return again entity object but do not pass entity original object I have to convert that object to dto again
       // map DTO -> Entity
         TcsEmployee emp = modelMapper.map(dto, TcsEmployee.class);
         //save entity
         TcsEmployee saved = tcsEmployeeRepository.save(emp);
         //  map saved entity → DTO for response
         return modelMapper.map(saved, EmployeeDTO.class);
    }
    public EmployeeDTO updateBusById(long id, EmployeeDTO empDto) { // update bus by id
        // Find existing entity
        TcsEmployee existing = tcsEmployeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
        // 2️⃣ Update fields
        existing.setName(empDto.getName());
        existing.setEmail(empDto.getEmail());
        existing.setPosition(empDto.getPosition());
//        existing.setStatus(empDto.getStatus());
        // 3️⃣ Save updated entity
        TcsEmployee saved = tcsEmployeeRepository.save(existing);

        // 4️⃣ Map entity → DTO for response
        return modelMapper.map(saved, EmployeeDTO.class);
    }
}
