package ua.edu.sumdu.coursework.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ua.edu.sumdu.coursework.service.TravelPlanService;
import ua.edu.sumdu.coursework.dto.TravelPlanFilter;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final TravelPlanService travelPlanService;

    public AdminController(TravelPlanService travelPlanService) {
        this.travelPlanService = travelPlanService;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("plans", travelPlanService.search(new TravelPlanFilter()));
        return "admin/dashboard";
    }
}