package ua.edu.sumdu.coursework.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.sumdu.coursework.domain.Location;
import ua.edu.sumdu.coursework.domain.TravelPlan;
import ua.edu.sumdu.coursework.dto.LocationForm;
import ua.edu.sumdu.coursework.repository.LocationRepository;
import ua.edu.sumdu.coursework.repository.TravelPlanRepository;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class LocationService {

    private final LocationRepository locationRepository;
    private final TravelPlanRepository travelPlanRepository;

    public LocationService(LocationRepository locationRepository,
                           TravelPlanRepository travelPlanRepository) {
        this.locationRepository = locationRepository;
        this.travelPlanRepository = travelPlanRepository;
    }

    @Transactional(readOnly = true)
    public List<Location> findByPlan(UUID planId) {
        return locationRepository.findByTravelPlanIdOrderByVisitOrderAsc(planId);
    }

    public Location addToPlan(UUID planId, LocationForm form) {
        TravelPlan plan = travelPlanRepository.findById(planId)
                .orElseThrow(() -> new IllegalArgumentException("План не знайдено"));

        Location location = new Location();
        location.setTravelPlan(plan);
        applyForm(location, form);

        if (location.getVisitOrder() == null) {
            Integer max = locationRepository.maxVisitOrder(planId);
            location.setVisitOrder(max + 1);
        }

        Location saved = locationRepository.save(location);
        plan.getLocations().add(saved);
        return saved;
    }

    public void delete(UUID locationId) {
        locationRepository.deleteById(locationId);
    }

    private void applyForm(Location location, LocationForm form) {
        location.setName(form.getName());
        location.setAddress(form.getAddress());
        location.setLatitude(form.getLatitude());
        location.setLongitude(form.getLongitude());
        location.setVisitOrder(form.getVisitOrder());
        location.setArrivalDate(form.getArrivalDate());
        location.setDepartureDate(form.getDepartureDate());
        location.setBudget(form.getBudget());
        location.setNotes(form.getNotes());
    }
}