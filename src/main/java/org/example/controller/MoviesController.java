package org.example.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.example.dto.MovieDTO;
import org.example.entity.Movie;
import org.example.entity.Seance;
import org.example.service.MovieService;
import org.example.service.SeanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/movies")
public class MoviesController {
    private final MovieService movieService;
    private final SeanceService seanceService;

    public MoviesController(MovieService service, SeanceService seanceService) {
        this.movieService = service;
        this.seanceService = seanceService;
    }

    @PostMapping("/add")
    public String addMovie(
            @Valid @ModelAttribute MovieDTO dto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addAttribute("errors", bindingResult.getAllErrors());
            return "redirect:/movies";
        }
        if (movieService.save(dto)) {
            return "Movies";
        }
        return "Error";
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable(name = "id") Integer id, Model model) {
        Movie movie = movieService.findById(id);
        List<Seance> upcoming = seanceService.getUpcomingSeances(id);
        model.addAttribute("movie", movie);
        model.addAttribute("upcoming", upcoming);
        return "MovieView";
    }

    @GetMapping
    public String getAll(@RequestParam(name = "genre", required = false) String genre, Model model) {
        List<Movie> list;
        if (genre == null) {
            list = movieService.getAll();
        } else
            list = movieService.findByGenre(genre);
        model.addAttribute("movies", list);
        return "Movies";
    }
}
