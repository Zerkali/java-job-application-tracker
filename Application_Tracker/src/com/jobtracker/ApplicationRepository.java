package com.jobtracker;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository {

    void save(JobApplication application);

    List<JobApplication> findAll();

    Optional<JobApplication> findById(int id);

    void deleteById(int id);
}