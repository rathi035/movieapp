package com.example.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product.entity.Movie;
import com.example.product.repository.MovieRepo;

@Service
public class MovieService {

    @Autowired
    MovieRepo repo;

    public Movie add(Movie m) {
        return repo.save(m);
    }

    public List<Movie> getAll() {
        return repo.findAll();
    }

    public Movie getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public String delete(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Movie deleted";
        }
        return "Movie not found";
    }
}