package com.bank.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "reports")
public class Report {
    @Id
    private String reportId;
    private String reportType;
    private Date generatedOn;
    
    @ManyToOne
    @JoinColumn(name = "generated_by")
    private Admin generatedBy;

    public String getReportId() { return reportId; }
    public void setReportId(String reportId) { this.reportId = reportId; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
    public Date getGeneratedOn() { return generatedOn; }
    public void setGeneratedOn(Date generatedOn) { this.generatedOn = generatedOn; }
    public Admin getGeneratedBy() { return generatedBy; }
    public void setGeneratedBy(Admin generatedBy) { this.generatedBy = generatedBy; }

    public void generate() {}
}
