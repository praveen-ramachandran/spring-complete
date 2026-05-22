package com.play.repository;

import com.play.bo.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Repository


public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Standard JPA method
    List<Employee> getEmployees();

    // Custom SQL query (using JPQL)
    @Query("SELECT name FROM Employee WHERE dept LIKE %:keyword%")
    List<String> getEmployeesNames(@Param("keyword") String keyword);

    // If you want to use native SQL instead of JPQL
    // @Query(value = "SELECT * FROM Book WHERE title LIKE %:keyword%", nativeQuery = true)
    // List<Book> searchByTitleKeyword(@Param("keyword") String keyword);
}

