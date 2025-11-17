package com.restcontroller.creatingAPIs.controller;

import com.restcontroller.creatingAPIs.DTO.EmployeeDTO;
import com.restcontroller.creatingAPIs.DTO.EmployeeResponseDTO;
import com.restcontroller.creatingAPIs.entity.Employee;
import com.restcontroller.creatingAPIs.entity.Employee_Docs;
import com.restcontroller.creatingAPIs.repository.EmployeeRepository;
import com.restcontroller.creatingAPIs.repository.UserRepository;
import com.restcontroller.creatingAPIs.services.EmployeeService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private EmployeeService employeeService;
    private EmployeeDTO employeeDTO;

    public EmployeeController(EmployeeRepository employeeRepository, EmployeeService employeeService) {
        this.employeeRepository = employeeRepository;
        this.employeeService = employeeService;

    }

    @GetMapping
    public List<EmployeeDTO> getEmployees() {
        return employeeRepository.findAll().stream()
                .map(EmployeeDTO::new)  // Uses your constructor
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable("id") Long employeeId) {
        Optional<Employee> employee = employeeRepository.findById(employeeId);

        if (employee.isPresent()) {
            EmployeeDTO response = new EmployeeDTO(employee.get());
            return ResponseEntity.ok(response);

        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping(consumes = "multipart/form-data")
    public Employee addEmployee(
            @ModelAttribute EmployeeDTO employeeDTO,
            @RequestParam(value = "offerLetter", required = false) MultipartFile offerLetter,
            @RequestParam(value = "idProof", required = false) MultipartFile idProof
    ) throws IOException {

        Employee saved = employeeService.saveEmployee(employeeDTO, offerLetter, idProof);
        return employeeRepository.save(saved);

    }


    @PatchMapping(value = "/{id}", consumes = "multipart/form-data")
    public Employee updateEmployee(
            @PathVariable Long id,
            @ModelAttribute EmployeeResponseDTO employeeResponseDTO,
            @RequestPart(value = "offerLetter", required = false) MultipartFile offerLetter,
            @RequestPart(value = "idProof", required = false) MultipartFile idProof

    ) throws IOException {


        Employee saved = employeeService.updateEmployee(employeeResponseDTO , id ,offerLetter, idProof);
        return employeeRepository.save(saved);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Employee Successfully Deleted"));
        } else {
            return ResponseEntity.ok(Map.of("message", "Unable to Delete User"));
        }
    }

}

