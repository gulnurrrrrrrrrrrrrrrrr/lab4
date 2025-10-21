package com.example.demo.controller;

import com.example.demo.model.ApplicationRequest;
import com.example.demo.service.ApplicationRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/requests")
public class ApplicationRequestController {

    private final ApplicationRequestService service;

    public ApplicationRequestController(ApplicationRequestService service) {
        this.service = service;
    }

    @GetMapping
    public String listAll(Model model) {
        model.addAttribute("requests", service.getAll());
        return "requests/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        return "requests/form";
    }

    @PostMapping
    public String save(ApplicationRequest request) {
        request.setHandled(false);
        service.save(request);
        return "redirect:/requests";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        ApplicationRequest request = service.getById(id);
        model.addAttribute("request", request);
        return "requests/detail";
    }

    @PostMapping("/{id}/process")
    public String process(@PathVariable Long id) {
        ApplicationRequest request = service.getById(id);
        if (request != null) {
            request.setHandled(true);
            service.save(request);
        }
        return "redirect:/requests/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/requests";
    }

    @GetMapping("/pending")
    public String pending(Model model) {
        model.addAttribute("requests", service.getHandled(false));
        return "requests/list";
    }

    @GetMapping("/processed")
    public String processed(Model model) {
        model.addAttribute("requests", service.getHandled(true));
        return "requests/list";
    }
}
