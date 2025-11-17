package com.restcontroller.creatingAPIs.repository;

import com.restcontroller.creatingAPIs.entity.EmployeeAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeAssignmentRepository extends JpaRepository<EmployeeAssignment,Long> {
        List<EmployeeAssignment> findByEmployee_EmployeeId(Long employeeId);
}
