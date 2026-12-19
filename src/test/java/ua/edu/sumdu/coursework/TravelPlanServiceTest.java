package ua.edu.sumdu.coursework;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.sumdu.coursework.domain.TravelPlan;
import ua.edu.sumdu.coursework.dto.TravelPlanForm;
import ua.edu.sumdu.coursework.service.TravelPlanService;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
class TravelPlanServiceTest {

    @Autowired
    private TravelPlanService travelPlanService;

    @Test
    void createPlanPersistsData() {
        TravelPlanForm form = new TravelPlanForm();
        form.setTitle("Тестова подорож");
        form.setDescription("Опис");
        form.setStartDate(LocalDate.of(2027, 5, 1));
        form.setEndDate(LocalDate.of(2027, 5, 10));
        form.setBudget(new BigDecimal("1500.00"));
        form.setCurrency("USD");
        form.setIsPublic(true);

        TravelPlan plan = travelPlanService.create(form);

        assertNotNull(plan.getId());
        assertEquals("Тестова подорож", plan.getTitle());
        assertEquals("USD", plan.getCurrency());
    }
}