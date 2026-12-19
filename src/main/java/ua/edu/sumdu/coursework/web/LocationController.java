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
import ua.edu.sumdu.coursework.dto.LocationForm;
import ua.edu.sumdu.coursework.service.LocationService;

import java.util.UUID;

@Controller
@RequestMapping("/plans/{planId}/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping("/new")
    public String createForm(@PathVariable UUID planId, Model model) {
        model.addAttribute("form", new LocationForm());
        model.addAttribute("planId", planId);
        return "locations/form";
    }

    @PostMapping
    public String create(@PathVariable UUID planId,
                         @Valid @ModelAttribute("form") LocationForm form,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("planId", planId);
            return "locations/form";
        }
        locationService.addToPlan(planId, form);
        return "redirect:/plans/" + planId;
    }

    @PostMapping("/{locationId}/delete")
    public String delete(@PathVariable UUID planId, @PathVariable UUID locationId) {
        locationService.delete(locationId);
        return "redirect:/plans/" + planId;
    }
}