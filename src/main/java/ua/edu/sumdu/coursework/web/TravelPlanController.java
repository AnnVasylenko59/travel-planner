package ua.edu.sumdu.coursework.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ua.edu.sumdu.coursework.domain.TravelPlan;
import ua.edu.sumdu.coursework.dto.TravelPlanFilter;
import ua.edu.sumdu.coursework.dto.TravelPlanForm;
import ua.edu.sumdu.coursework.service.TravelPlanService;
import ua.edu.sumdu.coursework.service.TripAnalyticsService;

import java.util.UUID;

@Controller
@RequestMapping("/plans")
public class TravelPlanController {

    private final TravelPlanService travelPlanService;
    private final TripAnalyticsService tripAnalyticsService;

    public TravelPlanController(TravelPlanService travelPlanService,
                                TripAnalyticsService tripAnalyticsService) {
        this.travelPlanService = travelPlanService;
        this.tripAnalyticsService = tripAnalyticsService;
    }

    @GetMapping
    public String list(@ModelAttribute("filter") TravelPlanFilter filter, Model model) {
        model.addAttribute("plans", travelPlanService.search(filter));
        return "plans/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable UUID id, Model model) {
        TravelPlan plan = travelPlanService.findWithLocations(id);
        model.addAttribute("plan", plan);
        model.addAttribute("totalSpent", tripAnalyticsService.totalSpent(plan));
        model.addAttribute("remaining", tripAnalyticsService.remaining(plan));
        model.addAttribute("overBudget", tripAnalyticsService.isOverBudget(plan));
        model.addAttribute("routeIssues", tripAnalyticsService.validateRoute(plan));
        return "plans/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("form", new TravelPlanForm());
        return "plans/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") TravelPlanForm form,
                         BindingResult result) {
        if (result.hasErrors()) {
            return "plans/form";
        }
        travelPlanService.create(form);
        return "redirect:/plans";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable UUID id, Model model) {
        TravelPlan plan = travelPlanService.findWithLocations(id);
        TravelPlanForm form = new TravelPlanForm();
        form.setTitle(plan.getTitle());
        form.setDescription(plan.getDescription());
        form.setStartDate(plan.getStartDate());
        form.setEndDate(plan.getEndDate());
        form.setBudget(plan.getBudget());
        form.setCurrency(plan.getCurrency());
        form.setIsPublic(plan.getIsPublic());
        model.addAttribute("form", form);
        model.addAttribute("planId", id);
        return "plans/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable UUID id,
                         @Valid @ModelAttribute("form") TravelPlanForm form,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("planId", id);
            return "plans/form";
        }
        travelPlanService.update(id, form);
        return "redirect:/plans/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable UUID id) {
        travelPlanService.delete(id);
        return "redirect:/plans";
    }
}