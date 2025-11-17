package com.restcontroller.creatingAPIs.repository;

import com.restcontroller.creatingAPIs.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {
}
