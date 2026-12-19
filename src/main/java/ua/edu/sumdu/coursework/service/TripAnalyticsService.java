package ua.edu.sumdu.coursework.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.sumdu.coursework.domain.Location;
import ua.edu.sumdu.coursework.domain.TravelPlan;
import ua.edu.sumdu.coursework.repository.LocationRepository;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class TripAnalyticsService {

    private final LocationRepository locationRepository;

    public TripAnalyticsService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public BigDecimal totalSpent(TravelPlan plan) {
        return locationRepository.sumBudgetByPlanId(plan.getId());
    }

    public BigDecimal remaining(TravelPlan plan) {
        if (plan.getBudget() == null) {
            return null;
        }
        return plan.getBudget().subtract(totalSpent(plan));
    }

    public boolean isOverBudget(TravelPlan plan) {
        if (plan.getBudget() == null) {
            return false;
        }
        return totalSpent(plan).compareTo(plan.getBudget()) > 0;
    }

    public List<String> validateRoute(TravelPlan plan) {
        List<Location> locations = plan.getLocations();
        List<String> issues = new java.util.ArrayList<>();

        boolean hasCoords = locations.stream()
                .anyMatch(l -> l.getLatitude() != null && l.getLongitude() != null);
        if (!hasCoords && !locations.isEmpty()) {
            issues.add("Жодна локація не має координат");
        }

        List<Location> ordered = locations.stream()
                .filter(l -> l.getArrivalDate() != null && l.getDepartureDate() != null)
                .sorted(Comparator.comparing(Location::getArrivalDate))
                .toList();

        for (int i = 1; i < ordered.size(); i++) {
            Location prev = ordered.get(i - 1);
            Location curr = ordered.get(i);
            if (curr.getArrivalDate().isBefore(prev.getDepartureDate())) {
                issues.add("Перетин дат між " + prev.getName() + " та " + curr.getName());
            }
        }

        return issues;
    }
}