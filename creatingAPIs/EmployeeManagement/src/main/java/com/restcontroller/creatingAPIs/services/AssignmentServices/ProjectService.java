package com.restcontroller.creatingAPIs.services.AssignmentServices;

import com.restcontroller.creatingAPIs.entity.Project;
import com.restcontroller.creatingAPIs.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {


    private ProjectRepository projectRepository;
    private ProjectService(ProjectRepository projectRepository){
        this.projectRepository = projectRepository;
    }
    // Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Get project by ID
    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    // Create new project
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    // Update project
    public Project updateProject(Long id, Project projectDetails) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));

        project.setProjectName(projectDetails.getProjectName());
        return projectRepository.save(project);
    }

    // Delete project
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}
