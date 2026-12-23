package org.example.controller;

import org.example.dto.MovieDTO;
import org.example.entity.Movie;
import org.example.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/movies")
public class MoviesController {
private final MovieService service;

    public MoviesController(MovieService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public String addMovie(@ModelAttribute MovieDTO dto)
    {
        if (service.save(dto)) {
            return "Added";
        }
        return "Error";
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable(name = "id") Integer id) {
        return service.findById(id).toString();
    }

    @GetMapping
    public String getAll(@RequestParam(name = "genre", required = false) String genre, Model model) {
        List<Movie> list;
        if (genre == null) {
             list = service.getAll();
        } else
            list = service.findByGenre(genre);
        model.addAttribute("movies",list);
        return "Movies";
    }
}
