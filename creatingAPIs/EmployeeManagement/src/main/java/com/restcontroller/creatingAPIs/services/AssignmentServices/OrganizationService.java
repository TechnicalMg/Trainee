package com.restcontroller.creatingAPIs.services.AssignmentServices;


import com.restcontroller.creatingAPIs.entity.Organization;
import com.restcontroller.creatingAPIs.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrganizationService {


    private OrganizationRepository organizationRepository;
    private  OrganizationService(OrganizationRepository organizationRepository)
    {
        this.organizationRepository = organizationRepository;
    }
    // Get
    public List<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    // Get
    public Optional<Organization> getOrganizationById(Long id) {
        return organizationRepository.findById(id);
    }

    // Create
    public Organization createOrganization(Organization organization) {
        return organizationRepository.save(organization);
    }

    // Update
    public Organization updateOrganization(Long id, Organization organizationDetails) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found with id: " + id));

        organization.setOrganizationName(organizationDetails.getOrganizationName());
        return organizationRepository.save(organization);
    }

    // Delete
    public void deleteOrganization(Long id) {
        organizationRepository.deleteById(id);
    }
}
