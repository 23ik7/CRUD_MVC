package com.crud.mvc.springboot.thymeleafdemo.dao;

import java.util.List;

import com.crud.mvc.springboot.thymeleafdemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    public List<Employee> findAllByOrderByLastNameAsc();

}
