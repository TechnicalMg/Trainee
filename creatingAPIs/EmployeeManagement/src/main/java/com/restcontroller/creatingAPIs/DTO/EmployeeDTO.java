package com.restcontroller.creatingAPIs.DTO;

import com.restcontroller.creatingAPIs.entity.Employee;
import com.restcontroller.creatingAPIs.services.CloudinaryService;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
    public class EmployeeDTO {

    private Long employeeId;
    private String employeeCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone_no;
    private String dob;
    private String gender;
    private String maritalStatus;
    private String fatherName;

    // Job fields (flat)
    private String department;
    private String designation;
    private String organization;
    private String workLocation;
    private String manager;
    private String dateOfJoining;
    private String employementType;


    // Payroll fields (flat)
    private String salary;
    private String accountHolderName;
    private String accountNumber;
    private String bankName;
    private String ifscCode;
    private String pfNumber;
    private String deductionAmount;
    private String DeductionRate;
    private String netSalary;

    // Address fields (flat)
    private String street;
    private String buildingNo;
    private String city;
    private String state;
    private String postal_code;
    private String country;
    private String countryCode;

    // Document fields (flat)
    private String aadharNo;
    private String panNumber;







    public EmployeeDTO(){}

    public CloudinaryService cloudinaryService;


    public EmployeeDTO(Employee employee) {
        // Basic fields
        this.employeeId = employee.getEmployeeId();
        this.employeeCode = employee.getEmployeeCode();
        this.firstName = employee.getFirstName();
        this.lastName = employee.getLastName();
        this.email = employee.getEmail();
        this.phone_no = employee.getPhone_no();
        this.dob = employee.getDob();
        this.gender = employee.getGender();
        this.maritalStatus = employee.getMaritalStatus();
        this.fatherName = employee.getFatherName();

        // Flatten JobInfo
        if (employee.getJobInfo() != null) {
            this.department = employee.getJobInfo().getDepartment();
            this.designation = employee.getJobInfo().getDesignation();
            this.organization = employee.getJobInfo().getOrganization();
            this.workLocation = employee.getJobInfo().getWorkLocation();

            this.manager = employee.getJobInfo().getManager();
            this.dateOfJoining = employee.getJobInfo().getDateOfJoining();
            this.employementType = employee.getJobInfo().getEmployementType();
        }

        // Flatten PayrollInfo
        if (employee.getPayrollInfo() != null) {
            this.salary = employee.getPayrollInfo().getSalary();
            this.accountHolderName = employee.getPayrollInfo().getAccountHolderName();
            this.accountNumber = employee.getPayrollInfo().getAccountNumber();
            this.bankName = employee.getPayrollInfo().getBankName();
            this.ifscCode = employee.getPayrollInfo().getIfscCode();
            this.pfNumber = employee.getPayrollInfo().getPfNumber();
            this.DeductionRate = employee.getPayrollInfo().getDeductionRate();
            this.deductionAmount = employee.getPayrollInfo().getDeductionAmount();
            this.netSalary = employee.getPayrollInfo().getNetSalary();
        }

        // Flatten EmployeeAddress
        if (employee.getEmployeeAddress() != null) {
            this.street = employee.getEmployeeAddress().getStreet();
            this.buildingNo = employee.getEmployeeAddress().getBuildingNo();
            this.city = employee.getEmployeeAddress().getCity();
            this.state = employee.getEmployeeAddress().getState();
            this.postal_code = employee.getEmployeeAddress().getPostal_code();
            this.country = employee.getEmployeeAddress().getCountry();
            this.countryCode = employee.getEmployeeAddress().getCountryCode();
        }

        // Flatten Employee_Docs
        if (employee.getEmployeeDocs() != null) {
            this.aadharNo = employee.getEmployeeDocs().getAadharNo();
            this.panNumber = employee.getEmployeeDocs().getPanNumber();
//            this.offerLetter =employee.getEmployeeDocs().getOfferLetter();
//            this.idProof = employee.getEmployeeDocs().getIdProof();
        }
    }




        // Generate getters and setters (or use @Data from Lombok)
    }

