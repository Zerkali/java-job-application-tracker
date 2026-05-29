package com.jobtracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryApplicationRepository implements ApplicationRepository {

    private final List<JobApplication> applications = new ArrayList<>();

    @Override
    public void save(JobApplication application) {
        applications.add(application);
    }

    @Override
    public List<JobApplication> findAll() {
        return applications;
    }

    @Override
    public Optional<JobApplication> findById(int id) {
        return applications.stream()
                .filter(application -> application.getId() == id)
                .findFirst();
    }

    @Override
    public void deleteById(int id) {
        applications.removeIf(application -> application.getId() == id);
    }
}