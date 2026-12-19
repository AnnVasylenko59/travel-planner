package ua.edu.sumdu.coursework.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.sumdu.coursework.domain.TravelPlan;
import ua.edu.sumdu.coursework.dto.TravelPlanFilter;
import ua.edu.sumdu.coursework.dto.TravelPlanForm;
import ua.edu.sumdu.coursework.repository.TravelPlanRepository;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TravelPlanService {

    private final TravelPlanRepository travelPlanRepository;

    public TravelPlanService(TravelPlanRepository travelPlanRepository) {
        this.travelPlanRepository = travelPlanRepository;
    }

    @Transactional(readOnly = true)
    public List<TravelPlan> search(TravelPlanFilter filter) {
        return travelPlanRepository.search(
                filter.getCurrency(),
                filter.getFromDate(),
                filter.getToDate(),
                filter.getPublicOnly()
        );
    }

    @Transactional(readOnly = true)
    public TravelPlan findWithLocations(UUID id) {
        return travelPlanRepository.findWithLocationsById(id)
                .orElseThrow(() -> new IllegalArgumentException("План не знайдено"));
    }

    public TravelPlan create(TravelPlanForm form) {
        TravelPlan plan = new TravelPlan();
        applyForm(plan, form);
        return travelPlanRepository.save(plan);
    }

    public TravelPlan update(UUID id, TravelPlanForm form) {
        TravelPlan plan = travelPlanRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("План не знайдено"));
        applyForm(plan, form);
        return travelPlanRepository.save(plan);
    }

    public void delete(UUID id) {
        travelPlanRepository.deleteById(id);
    }

    private void applyForm(TravelPlan plan, TravelPlanForm form) {
        plan.setTitle(form.getTitle());
        plan.setDescription(form.getDescription());
        plan.setStartDate(form.getStartDate());
        plan.setEndDate(form.getEndDate());
        plan.setBudget(form.getBudget());
        plan.setCurrency(form.getCurrency());
        plan.setIsPublic(Boolean.TRUE.equals(form.getIsPublic()));
    }
}