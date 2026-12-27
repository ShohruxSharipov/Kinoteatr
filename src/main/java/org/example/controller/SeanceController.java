package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.SeanceDTO;
import org.example.dto.TicketDTO;
import org.example.entity.Movie;
import org.example.entity.Seance;
import org.example.service.MovieService;
import org.example.service.SeanceService;
import org.example.service.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("seances")
public class SeanceController {
    private final SeanceService seanceService;
    private final TicketService ticketService;
    private final MovieService movieService;

    public SeanceController(SeanceService service, TicketService ticketService, MovieService movieService) {
        this.seanceService = service;
        this.ticketService = ticketService;
        this.movieService = movieService;
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable(name = "id") Integer id, Model model) {
        Seance seance = seanceService.getById(id);
        Movie movie = movieService.findById(seance.getMovie().getId());

        model.addAttribute("seance", seance);
        model.addAttribute("movie",movie);
        model.addAttribute("number", ticketService.numberOfBookedSeats(id));
        return "SeanceView";
    }

    @PostMapping("/{id}/buy")
    public String saveTicket(
            @Valid @ModelAttribute TicketDTO dto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addAttribute("errors",bindingResult.getAllErrors());
            return "redirect:{id}";
        }
        System.out.println(dto);
        ticketService.saveTicket(dto);
        return "redirect:/movies";
    }

    @GetMapping()
    public String getAll(Model model) {
        seanceService.getAll().forEach(System.out::println);
        model.addAttribute("seances", seanceService.getAll());
        return "Seances";
    }

    @PostMapping
    public String add(@Valid @ModelAttribute SeanceDTO dto) {
        if (seanceService.save(dto)) {
            return "Movies";
        }
        return "404";
    }
}
