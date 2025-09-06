package com.example.TCSEmployee.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmployeeDTO {
    long id;
    @NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")

    private  String name;
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private  String email;
    @NotBlank(message = "Position is mandatory")
    private  String position;
    @NotBlank(message = "Status is mandatory")
    private  String status;

   public EmployeeDTO() {}
    public EmployeeDTO(Long id, String name, String email, String position, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.position = position;
        this.status = status;

    }
    public void setId(long id) {
        this.id = id;
    }
    public long getId() {
        return  id;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return  name;
    }
    public  void setEmail(String email) {
        this.email = email;
    }
    public  String getEmail() {
        return email;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    public String getPosition() {
        return position;
    }
    public  void setStatus(String status) {
        this.status = status;
    }
    public  String getStatus() {
        return  status;
    }


}
