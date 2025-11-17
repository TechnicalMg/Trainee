package com.restcontroller.creatingAPIs.services.AssignmentServices;

import com.restcontroller.creatingAPIs.entity.Employee;
import com.restcontroller.creatingAPIs.entity.EmployeeAssignment;
import com.restcontroller.creatingAPIs.repository.EmployeeAssignmentRepository;
import com.restcontroller.creatingAPIs.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class EmployeeAssignmentService {

    private EmployeeAssignmentRepository empRepo ;

    private EmployeeAssignmentService(EmployeeAssignmentRepository empRepo){
        this.empRepo = empRepo;
    }

//    GetAll
    public List<EmployeeAssignment> getAll(){
        return empRepo.findAll();
    }

//getById
    public Optional<EmployeeAssignment> getById(Long id){
           return empRepo.findById(id);
    }
//  Save
    public EmployeeAssignment createAssignment(EmployeeAssignment empAssign){
        return empRepo.save(empAssign);
    }
//Delete

    public void deleteAssign(Long id){
        empRepo.deleteById(id);
    }
//    Update
    public EmployeeAssignment updateAssign(EmployeeAssignment data, Long id){
        EmployeeAssignment assignment = empRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Assignment not Found with  Id"+ id));

        assignment.setEmployee(data.getEmployee());
        assignment.setDepartment(data.getDepartment());
        assignment.setProject(data.getProject());
        assignment.setOrganization(data.getOrganization());

        return empRepo.save(assignment);

    }

}

