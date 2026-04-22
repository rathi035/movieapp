package com.example.product.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.product.entity.Movie;

public interface MovieRepo extends JpaRepository<Movie, Integer> {

}