package com.sample.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sample.entity.Employee;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e\n" +
            "    WHERE (:id IS NULL OR e.id = :id)\n" +
            "    AND (:name IS NULL OR LOWER(e.name)\n" +
            "         LIKE LOWER(CONCAT('%', :name, '%')))\n" +
            "    AND (:department IS NULL OR\n" +
            "         LOWER(e.department) = LOWER(:department))")
    List<Employee> searchEmployees(
            @Param("id") Long id,
            @Param("name") String name,
            @Param("department") String department);
}