package ua.edu.sumdu.coursework.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TravelPlanForm {

    @NotBlank(message = "Назва не може бути порожньою")
    @Size(max = 200, message = "Назва не може перевищувати 200 символів")
    private String title;

    private String description;

    @NotNull(message = "Дата початку обов'язкова")
    private LocalDate startDate;

    @NotNull(message = "Дата завершення обов'язкова")
    private LocalDate endDate;

    @DecimalMin(value = "0.0", message = "Бюджет не може бути від'ємним")
    private BigDecimal budget;

    @NotBlank(message = "Валюта обов'язкова")
    @Size(min = 3, max = 3, message = "Код валюти має містити 3 символи")
    private String currency = "USD";

    private Boolean isPublic = false;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public BigDecimal getBudget() { return budget; }
    public void setBudget(BigDecimal budget) { this.budget = budget; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public Boolean getIsPublic() { return isPublic; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }
}