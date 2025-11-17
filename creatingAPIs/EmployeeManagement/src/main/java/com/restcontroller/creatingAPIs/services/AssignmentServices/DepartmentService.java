package com.restcontroller.creatingAPIs.services.AssignmentServices;

import com.restcontroller.creatingAPIs.entity.Department;
import com.restcontroller.creatingAPIs.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {


    private DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }
//    GET
    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }
//    GetBYId
    public Optional<Department> getDepartmentById(Long id){
        return departmentRepository.findById(id);
    }
//    POST
    public Department addDepartment(Department department){
        return departmentRepository.save(department);
    }
//    Update

    public Department updateDepartment(Long id , Department data){
        Department department = departmentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Department Not Found with id : " + id ));

        department.setDepartmentName(data.getDepartmentName());
        return departmentRepository.save(department);
    }
//    DELETE
    public void deleteDepartment(Long id ){
        departmentRepository.deleteById(id);
    }

}
