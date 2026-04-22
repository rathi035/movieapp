package com.example.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.product.entity.Movie;
import com.example.product.service.MovieService;

import javax.validation.Valid;

@RestController
@RequestMapping("/movie")
public class MovieController {

    @Autowired
    MovieService service;

    @PostMapping("/add")
    public Object addMovie(@Valid @RequestBody Movie m, BindingResult br) {

        if (br.hasErrors()) {
            return br.getAllErrors().get(0).getDefaultMessage();
        }

        return service.add(m);
    }

    @GetMapping("/all")
    public List<Movie> getAllMovies() {
        return service.getAll();
    }

    // 🔍 Search Movie by ID
    @GetMapping("/{id}")
    public Object getMovie(@PathVariable int id) {

        Movie m = service.getById(id);

        if (m != null) {
            return m;
        }

        return "Movie not found";
    }

    @PutMapping("/update/{id}")
    public Object updateMovie(@PathVariable int id, @RequestBody Movie m) {

        Movie existing = service.getById(id);

        if (existing != null) {
            existing.setMovieName(m.getMovieName());
            existing.setLanguage(m.getLanguage());
            existing.setGenre(m.getGenre());
            existing.setDuration(m.getDuration());
            existing.setTicketPrice(m.getTicketPrice());

            return service.add(existing);
        }

        return "Movie not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable int id) {
        return service.delete(id);
    }
}