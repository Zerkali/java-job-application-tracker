package com.jobtracker;

import java.util.List;

public class ApplicationService {

    private final ApplicationRepository repository;
    private int nextId = 1;

    public ApplicationService(ApplicationRepository repository) {
        this.repository = repository;
    }

    public void addApplication(String companyName, String position,
                               String applicationDate, ApplicationStatus status) {

        JobApplication application = new JobApplication(
                nextId++,
                companyName,
                position,
                applicationDate,
                status
        );

        repository.save(application);
    }

    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    public void updateStatus(int id, ApplicationStatus newStatus) {
        repository.findById(id)
                .ifPresent(application -> application.setStatus(newStatus));
    }

    public void deleteApplication(int id) {
        repository.deleteById(id);
    }

    public List<JobApplication> findByStatus(ApplicationStatus status) {
        return repository.findAll()
                .stream()
                .filter(application -> application.getStatus() == status)
                .toList();
    }
}