package com.example.TCSEmployee.repository;

import com.example.TCSEmployee.entity.TcsEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TcsEmployeeRepository extends JpaRepository<TcsEmployee, Long> {
    // Native SQL query to get all employees
    @Query(value = "SELECT * FROM tcs_employee", nativeQuery = true)
    List<TcsEmployee> findAllEmployees();

    @Query(value = "SELECT * FROM tcs_employee WHERE id = :id", nativeQuery = true)
    TcsEmployee findEmployeeByIdNative(@Param("id") Long id);
}
