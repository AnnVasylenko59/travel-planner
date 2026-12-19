package ua.edu.sumdu.coursework.dto;

import java.time.LocalDate;

public class TravelPlanFilter {

    private String currency;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Boolean publicOnly;

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public LocalDate getFromDate() { return fromDate; }
    public void setFromDate(LocalDate fromDate) { this.fromDate = fromDate; }

    public LocalDate getToDate() { return toDate; }
    public void setToDate(LocalDate toDate) { this.toDate = toDate; }

    public Boolean getPublicOnly() { return publicOnly; }
    public void setPublicOnly(Boolean publicOnly) { this.publicOnly = publicOnly; }
}