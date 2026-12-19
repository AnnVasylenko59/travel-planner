package ua.edu.sumdu.coursework.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class LocationForm {

    @NotBlank(message = "Назва локації обов'язкова")
    @Size(max = 200, message = "Назва не може перевищувати 200 символів")
    private String name;

    private String address;

    @DecimalMin(value = "-90.0", message = "Широта від -90 до 90")
    @DecimalMax(value = "90.0", message = "Широта від -90 до 90")
    private BigDecimal latitude;

    @DecimalMin(value = "-180.0", message = "Довгота від -180 до 180")
    @DecimalMax(value = "180.0", message = "Довгота від -180 до 180")
    private BigDecimal longitude;

    private Integer visitOrder;

    private OffsetDateTime arrivalDate;
    private OffsetDateTime departureDate;

    @DecimalMin(value = "0.0", message = "Бюджет не може бути від'ємним")
    private BigDecimal budget;

    private String notes;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }

    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }

    public Integer getVisitOrder() { return visitOrder; }
    public void setVisitOrder(Integer visitOrder) { this.visitOrder = visitOrder; }

    public OffsetDateTime getArrivalDate() { return arrivalDate; }
    public void setArrivalDate(OffsetDateTime arrivalDate) { this.arrivalDate = arrivalDate; }

    public OffsetDateTime getDepartureDate() { return departureDate; }
    public void setDepartureDate(OffsetDateTime departureDate) { this.departureDate = departureDate; }

    public BigDecimal getBudget() { return budget; }
    public void setBudget(BigDecimal budget) { this.budget = budget; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}