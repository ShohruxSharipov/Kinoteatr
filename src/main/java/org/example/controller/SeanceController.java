package org.example.controller;

import org.example.dto.SeanceDTO;
import org.example.service.SeanceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("seances")
public class SeanceController {
    private final SeanceService service;

    public SeanceController(SeanceService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable(name = "id") Integer id) {
        return service.getById(id).toString();
    }

    @GetMapping("")
    public String getAll() {
        service.getAll().forEach(System.out::println);
        return "";
    }

    @PostMapping
    public String add(@ModelAttribute SeanceDTO dto) {
        if (service.save(dto)) {
            return "Done";
        }
        return "Error";
    }
}
