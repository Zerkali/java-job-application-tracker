package com.jobtracker;

public class JobApplication {

    private final int id;
    private String companyName;
    private String position;
    private String applicationDate;
    private ApplicationStatus status;

    public JobApplication(int id, String companyName, String position,
                          String applicationDate, ApplicationStatus status) {
        this.id = id;
        this.companyName = companyName;
        this.position = position;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getPosition() {
        return position;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return id + " | " + companyName + " | " + position + " | "
                + applicationDate + " | " + status;
    }
}