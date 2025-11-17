package com.restcontroller.creatingAPIs.services;

import com.restcontroller.creatingAPIs.DTO.EmployeeDTO;
import com.restcontroller.creatingAPIs.DTO.EmployeeResponseDTO;
import com.restcontroller.creatingAPIs.entity.*;
import com.restcontroller.creatingAPIs.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.function.Consumer;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final CloudinaryService cloudinaryService;

   @Transactional
   public Employee saveEmployee(EmployeeDTO employeeDTO , MultipartFile offerLetter ,MultipartFile idProof) throws IOException {

       if (employeeRepository.existsByEmail(employeeDTO.getEmail())) {
           throw new RuntimeException("Email already exists");
       }

       String offerLetterUrl = null;
       String idProofUrl = null;

       if (offerLetter != null && !offerLetter.isEmpty()) {
           offerLetterUrl = cloudinaryService.uploadFile(offerLetter, "offer-letters");
       }

       if (idProof != null && !idProof.isEmpty()) {
           idProofUrl = cloudinaryService.uploadFile(idProof, "id-proofs");
       }

//     PersonalInfo Saved
       Employee employee = new Employee();
       employee.setFirstName(employeeDTO.getFirstName());
       employee.setLastName(employeeDTO.getLastName());
       employee.setGender(employeeDTO.getGender());
       employee.setEmail(employeeDTO.getEmail());
       employee.setDob(employeeDTO.getDob());
       employee.setMaritalStatus(employeeDTO.getMaritalStatus());
       employee.setFatherName(employeeDTO.getFatherName());
       employee.setPhone_no(employeeDTO.getPhone_no());


//       JobInfo Saved
       Employee_Job employeeJob = new Employee_Job();

       employeeJob.setDepartment(employeeDTO.getDepartment());
       employeeJob.setManager(employeeDTO.getManager());
       employeeJob.setEmployementType(employeeDTO.getEmployementType());

       employeeJob.setOrganization(employeeDTO.getOrganization());
       employeeJob.setDateOfJoining(employeeDTO.getDateOfJoining());
       employeeJob.setWorkLocation(employeeDTO.getWorkLocation());
       employeeJob.setDesignation(employeeDTO.getDesignation());
       employeeJob.setEmployee(employee);
       employee.setJobInfo(employeeJob);

//       payrollInfo Saved
       Employee_Payroll employeePayroll = new Employee_Payroll();
       employeePayroll.setSalary(employeeDTO.getSalary());
       employeePayroll.setPfNumber(employeeDTO.getPfNumber());
       employeePayroll.setAccountNumber(employeeDTO.getAccountNumber());
       employeePayroll.setIfscCode(employeeDTO.getIfscCode());
       employeePayroll.setAccountHolderName(employeeDTO.getAccountHolderName());
       employeePayroll.setBankName(employeeDTO.getBankName());
       employeePayroll.setDeductionAmount(employeeDTO.getDeductionAmount());
       employeePayroll.setDeductionRate(employeeDTO.getDeductionRate());
       employeePayroll.setNetSalary(employeeDTO.getNetSalary());
       employeePayroll.setEmployee(employee);
       employee.setPayrollInfo(employeePayroll);

//       AddressInfo Saved
       Employee_Address employeeAddress = new Employee_Address();
       employeeAddress.setCountry(employeeDTO.getCountry());
       employeeAddress.setCountryCode(employeeDTO.getCountryCode());
       employeeAddress.setPostal_code(employeeDTO.getPostal_code());
       employeeAddress.setState(employeeDTO.getState());
       employeeAddress.setCity(employeeDTO.getCity());
       employeeAddress.setBuildingNo(employeeDTO.getBuildingNo());
       employeeAddress.setStreet(employeeDTO.getStreet());
       employeeAddress.setEmployee(employee);
       employee.setEmployeeAddress(employeeAddress);

//       Document Saved
       Employee_Docs employeeDocs = new Employee_Docs();
       employeeDocs.setAadharNo(employeeDTO.getAadharNo());
       employeeDocs.setPanNumber(employeeDTO.getPanNumber());
       employeeDocs.setOfferLetter(offerLetterUrl);
       employeeDocs.setIdProof(idProofUrl);
       employeeDocs.setEmployee(employee);
       employee.setEmployeeDocs(employeeDocs);

       Employee saved = employeeRepository.save(employee);

       saved.setEmployeeCode("E" + String.format("%03d", saved.getEmployeeId()));

       return employeeRepository.save(saved);
   }

    public EmployeeService(EmployeeRepository employeeRepository, CloudinaryService cloudinaryService) {
        this.employeeRepository = employeeRepository;
        this.cloudinaryService = cloudinaryService;
    }

    public Employee updateEmployee(EmployeeResponseDTO employeeResponseDTO, Long id , MultipartFile offerLetter, MultipartFile idProof) throws IOException {

        Employee employeeExists = employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found with id: " + id));
        if (employeeResponseDTO.getEmail() != null &&
                !employeeResponseDTO.getEmail().equals(employeeExists.getEmail())) {
            // Check if the NEW email already exists for ANOTHER employee
            if (employeeRepository.existsByEmail(employeeResponseDTO.getEmail())) {
                throw new RuntimeException("Email already exists for another employee");
            }
        }



        if(idProof !=null && !idProof.isEmpty()){
           String idProofUrl = cloudinaryService.uploadFile(idProof , "id-proofs");
            employeeExists.getEmployeeDocs().setIdProof(idProofUrl);

        }
        if (offerLetter !=null && !offerLetter.isEmpty()){
            String offerLetterUrl = cloudinaryService.uploadFile(offerLetter, "offer-letters");
            employeeExists.getEmployeeDocs().setOfferLetter(offerLetterUrl);
        }

       
        updateIfNotEmpty(employeeResponseDTO.getFirstName(), employeeExists::setFirstName);
        updateIfNotEmpty(employeeResponseDTO.getLastName(), employeeExists::setLastName);
        updateIfNotEmpty(employeeResponseDTO.getEmail(), employeeExists::setEmail);
        updateIfNotEmpty(employeeResponseDTO.getPhone_no(), employeeExists::setPhone_no);
        updateIfNotEmpty(employeeResponseDTO.getDob(), employeeExists::setDob);
        updateIfNotEmpty(employeeResponseDTO.getGender(), employeeExists::setGender);
        updateIfNotEmpty(employeeResponseDTO.getMaritalStatus(), employeeExists::setMaritalStatus);
        updateIfNotEmpty(employeeResponseDTO.getFatherName(), employeeExists::setFatherName);

        // ========== UPDATE JOB INFO FIELDS ==========
        if (employeeExists.getJobInfo() != null) {




            updateIfNotEmpty(employeeResponseDTO.getDepartment(), employeeExists.getJobInfo()::setDepartment);
            updateIfNotEmpty(employeeResponseDTO.getDesignation(), employeeExists.getJobInfo()::setDesignation);
            updateIfNotEmpty(employeeResponseDTO.getOrganization(), employeeExists.getJobInfo()::setOrganization);
            updateIfNotEmpty(employeeResponseDTO.getWorkLocation(), employeeExists.getJobInfo()::setWorkLocation);
            updateIfNotEmpty(employeeResponseDTO.getManager(), employeeExists.getJobInfo()::setManager);
            updateIfNotEmpty(employeeResponseDTO.getDateOfJoining(), employeeExists.getJobInfo()::setDateOfJoining);
            updateIfNotEmpty(employeeResponseDTO.getEmployementType(), employeeExists.getJobInfo()::setEmployementType);

        }

        // ========== UPDATE PAYROLL INFO FIELDS ==========
        if (employeeExists.getPayrollInfo() != null) {
            updateIfNotEmpty(employeeResponseDTO.getSalary(), employeeExists.getPayrollInfo()::setSalary);
            updateIfNotEmpty(employeeResponseDTO.getAccountHolderName(), employeeExists.getPayrollInfo()::setAccountHolderName);
            updateIfNotEmpty(employeeResponseDTO.getAccountNumber(), employeeExists.getPayrollInfo()::setAccountNumber);
            updateIfNotEmpty(employeeResponseDTO.getBankName(), employeeExists.getPayrollInfo()::setBankName);
            updateIfNotEmpty(employeeResponseDTO.getIfscCode(), employeeExists.getPayrollInfo()::setIfscCode);
            updateIfNotEmpty(employeeResponseDTO.getPfNumber(), employeeExists.getPayrollInfo()::setPfNumber);
            updateIfNotEmpty(employeeResponseDTO.getDeductionAmount(),employeeExists.getPayrollInfo()::setDeductionAmount);
            updateIfNotEmpty(employeeResponseDTO.getDeductionRate(),employeeExists.getPayrollInfo()::setDeductionRate);
            updateIfNotEmpty(employeeResponseDTO.getNetSalary(),employeeExists.getPayrollInfo()::setNetSalary);
        }

        // ========== UPDATE ADDRESS INFO FIELDS ==========
        if (employeeExists.getEmployeeAddress() != null) {
            updateIfNotEmpty(employeeResponseDTO.getStreet(), employeeExists.getEmployeeAddress()::setStreet);
            updateIfNotEmpty(employeeResponseDTO.getBuildingNo(), employeeExists.getEmployeeAddress()::setBuildingNo);
            updateIfNotEmpty(employeeResponseDTO.getCity(), employeeExists.getEmployeeAddress()::setCity);
            updateIfNotEmpty(employeeResponseDTO.getState(), employeeExists.getEmployeeAddress()::setState);
            updateIfNotEmpty(employeeResponseDTO.getPostal_code(), employeeExists.getEmployeeAddress()::setPostal_code);
            updateIfNotEmpty(employeeResponseDTO.getCountry(), employeeExists.getEmployeeAddress()::setCountry);
            updateIfNotEmpty(employeeResponseDTO.getCountryCode(), employeeExists.getEmployeeAddress()::setCountryCode);
        }

        // ========== UPDATE GOVERNMENT/DOCUMENT INFO FIELDS ==========
        if (employeeExists.getEmployeeDocs() != null) {

            updateIfNotEmpty(employeeResponseDTO.getAadharNo(), employeeExists.getEmployeeDocs()::setAadharNo);
            updateIfNotEmpty(employeeResponseDTO.getPanNumber(), employeeExists.getEmployeeDocs()::setPanNumber);


        }
        Employee saved = employeeRepository.save(employeeExists);
        return employeeRepository.save(saved);
    }

    private void updateIfNotEmpty(String value, Consumer<String> setter) {
        if (value != null && !value.isEmpty()) {
            setter.accept(value);
        }
   }

    public String uploadFileToCloudinary(MultipartFile file, String folder) throws IOException {
        return cloudinaryService.uploadFile(file, folder);
    }
}