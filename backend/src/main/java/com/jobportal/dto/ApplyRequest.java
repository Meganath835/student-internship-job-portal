package com.jobportal.dto;

public class ApplyRequest {
    private Long jobId;
    private Long studentId;
    private String studentName;
    private String studentDescription;

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentDescription() { return studentDescription; }
    public void setStudentDescription(String studentDescription) { this.studentDescription = studentDescription; }
}
