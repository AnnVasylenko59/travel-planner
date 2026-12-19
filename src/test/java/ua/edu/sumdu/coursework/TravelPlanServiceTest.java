package ua.edu.sumdu.coursework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.sumdu.coursework.domain.Location;
import ua.edu.sumdu.coursework.domain.TravelPlan;
import ua.edu.sumdu.coursework.dto.LocationForm;
import ua.edu.sumdu.coursework.dto.TravelPlanFilter;
import ua.edu.sumdu.coursework.dto.TravelPlanForm;
import ua.edu.sumdu.coursework.repository.TravelPlanRepository;
import ua.edu.sumdu.coursework.service.LocationService;
import ua.edu.sumdu.coursework.service.TravelPlanService;
import ua.edu.sumdu.coursework.service.TripAnalyticsService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
class TravelPlanServiceTest {

    @Autowired
    private TravelPlanService travelPlanService;

    @Autowired
    private LocationService locationService;

    @Autowired
    private TripAnalyticsService tripAnalyticsService;

    private TravelPlanForm samplePlanForm(String title, String currency, boolean isPublic) {
        TravelPlanForm form = new TravelPlanForm();
        form.setTitle(title);
        form.setDescription("Опис");
        form.setStartDate(LocalDate.of(2027, 5, 1));
        form.setEndDate(LocalDate.of(2027, 5, 10));
        form.setBudget(new BigDecimal("1500.00"));
        form.setCurrency(currency);
        form.setIsPublic(isPublic);
        return form;
    }

    @Autowired
    private TravelPlanRepository travelPlanRepository;

    @BeforeEach
    void cleanDatabase() {
        travelPlanRepository.deleteAll();
    }

    @Test
    void createPlanPersistsData() {
        TravelPlan plan = travelPlanService.create(samplePlanForm("Тестова подорож", "USD", true));

        assertNotNull(plan.getId());
        assertEquals("Тестова подорож", plan.getTitle());
        assertEquals("USD", plan.getCurrency());
        assertTrue(plan.getIsPublic());
    }

    @Test
    void filterByCurrencyReturnsOnlyMatching() {
        travelPlanService.create(samplePlanForm("UAH план", "UAH", true));
        travelPlanService.create(samplePlanForm("USD план", "USD", true));

        TravelPlanFilter filter = new TravelPlanFilter();
        filter.setCurrency("UAH");

        List<TravelPlan> result = travelPlanService.search(filter);
        assertEquals(1, result.size());
        assertEquals("UAH план", result.get(0).getTitle());
    }

    @Test
    void updatePlanChangesTitle() {
        TravelPlan plan = travelPlanService.create(samplePlanForm("Стара назва", "USD", false));
        TravelPlanForm updated = samplePlanForm("Нова назва", "EUR", true);

        TravelPlan result = travelPlanService.update(plan.getId(), updated);

        assertEquals("Нова назва", result.getTitle());
        assertEquals("EUR", result.getCurrency());
        assertTrue(result.getIsPublic());
    }

    @Test
    void addLocationAutoAssignsVisitOrder() {
        TravelPlan plan = travelPlanService.create(samplePlanForm("План з локаціями", "USD", true));

        LocationForm first = new LocationForm();
        first.setName("Перша");
        first.setBudget(new BigDecimal("200.00"));
        Location savedFirst = locationService.addToPlan(plan.getId(), first);

        LocationForm second = new LocationForm();
        second.setName("Друга");
        second.setBudget(new BigDecimal("300.00"));
        Location savedSecond = locationService.addToPlan(plan.getId(), second);

        assertEquals(1, savedFirst.getVisitOrder());
        assertEquals(2, savedSecond.getVisitOrder());
    }

    @Test
    void analyticsCalculatesTotalAndRemaining() {
        TravelPlan plan = travelPlanService.create(samplePlanForm("Аналітика", "USD", true));

        LocationForm l1 = new LocationForm();
        l1.setName("Локація 1");
        l1.setBudget(new BigDecimal("500.00"));
        locationService.addToPlan(plan.getId(), l1);

        LocationForm l2 = new LocationForm();
        l2.setName("Локація 2");
        l2.setBudget(new BigDecimal("700.00"));
        locationService.addToPlan(plan.getId(), l2);

        TravelPlan loaded = travelPlanService.findWithLocations(plan.getId());

        assertEquals(new BigDecimal("1200.00"), tripAnalyticsService.totalSpent(loaded));
        assertEquals(new BigDecimal("300.00"), tripAnalyticsService.remaining(loaded));
        assertFalse(tripAnalyticsService.isOverBudget(loaded));
    }

    @Test
    void analyticsDetectsOverBudget() {
        TravelPlan plan = travelPlanService.create(samplePlanForm("Перевитрата", "USD", true));

        LocationForm l1 = new LocationForm();
        l1.setName("Дорога локація");
        l1.setBudget(new BigDecimal("2000.00"));
        locationService.addToPlan(plan.getId(), l1);

        TravelPlan loaded = travelPlanService.findWithLocations(plan.getId());

        assertTrue(tripAnalyticsService.isOverBudget(loaded));
    }

    @Test
    void routeValidationDetectsDateOverlap() {
        TravelPlan plan = travelPlanService.create(samplePlanForm("Маршрут", "USD", true));

        OffsetDateTime day1 = OffsetDateTime.of(2027, 6, 1, 10, 0, 0, 0, ZoneOffset.UTC);
        OffsetDateTime day3 = OffsetDateTime.of(2027, 6, 3, 18, 0, 0, 0, ZoneOffset.UTC);
        OffsetDateTime day2 = OffsetDateTime.of(2027, 6, 3, 12, 0, 0, 0, ZoneOffset.UTC);
        OffsetDateTime day5 = OffsetDateTime.of(2027, 6, 5, 15, 0, 0, 0, ZoneOffset.UTC);

        LocationForm first = new LocationForm();
        first.setName("Буковель");
        first.setLatitude(new BigDecimal("48.3572"));
        first.setLongitude(new BigDecimal("24.4116"));
        first.setArrivalDate(day1);
        first.setDepartureDate(day3);
        locationService.addToPlan(plan.getId(), first);

        LocationForm second = new LocationForm();
        second.setName("Яремче");
        second.setLatitude(new BigDecimal("48.4517"));
        second.setLongitude(new BigDecimal("24.5563"));
        second.setArrivalDate(day2);
        second.setDepartureDate(day5);
        locationService.addToPlan(plan.getId(), second);

        TravelPlan loaded = travelPlanService.findWithLocations(plan.getId());
        List<String> issues = tripAnalyticsService.validateRoute(loaded);

        assertFalse(issues.isEmpty());
        assertTrue(issues.stream().anyMatch(s -> s.contains("Перетин дат")));
    }
}