package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.MovieHall;

public interface MovieHallRepository extends JpaRepository<MovieHall, Long> {
}
