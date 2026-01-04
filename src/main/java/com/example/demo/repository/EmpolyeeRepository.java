package com.example.demo.repository;

import com.example.demo.models.Employee;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmpolyeeRepository extends CrudRepository<Employee,Long> {
}
