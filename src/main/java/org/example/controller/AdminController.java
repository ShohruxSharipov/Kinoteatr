package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/movies/add")
    public String addMoviePage() {
        return "admin/AddMovie";
    }

    @GetMapping("/seances/add")
    public String addSeancePage() {
        return "admin/AddSeance";
    }
}
