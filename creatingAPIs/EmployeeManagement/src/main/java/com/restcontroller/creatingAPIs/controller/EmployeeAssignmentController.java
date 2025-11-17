package com.restcontroller.creatingAPIs.controller;

import com.restcontroller.creatingAPIs.entity.EmployeeAssignment;
import com.restcontroller.creatingAPIs.services.AssignmentServices.EmployeeAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/assignments")
public class EmployeeAssignmentController {

    @Autowired
    private EmployeeAssignmentService assignmentService;

    @GetMapping
    public ResponseEntity<List<EmployeeAssignment>> getAllAssignment(){
        List<EmployeeAssignment> assignments = assignmentService.getAll();
        return  new ResponseEntity<>(assignments, HttpStatus.OK);
    };

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeAssignment> getAssignmentById(@PathVariable  Long id ){
        EmployeeAssignment assignment = assignmentService.getById(id)
                .orElseThrow(()-> new RuntimeException("Assignment not Found by id : "+ id));
        return new ResponseEntity<>(assignment , HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<EmployeeAssignment> createAssignment(@RequestBody EmployeeAssignment assignment) {
        EmployeeAssignment savedAssignment = assignmentService.createAssignment(assignment);
        return new ResponseEntity<>(savedAssignment, HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssign(id);
        return new ResponseEntity<>("Assignment deleted successfully", HttpStatus.OK);
    }
}
