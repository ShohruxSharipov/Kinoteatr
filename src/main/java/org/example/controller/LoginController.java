package org.example.controller;

import jakarta.servlet.http.HttpSession;
import org.example.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/login")
public class LoginController {
    private final AuthService service;

    public LoginController(AuthService service) {
        this.service = service;
    }


    @GetMapping
    public String getLoginPage() {
        return "Login";
    }

    @PostMapping
    public String login(
            @RequestParam(name = "login") String login,
            @RequestParam(name = "password") String password,
            RedirectAttributes attributes) {

        if (service.validate(login,password)) {
            return "redirect:/movies";
        }
        attributes.addFlashAttribute("warn","login or password is wrong !");
        return "redirect:/login";
    }
}
