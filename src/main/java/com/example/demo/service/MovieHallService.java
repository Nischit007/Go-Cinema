package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.MovieHall;
import com.example.demo.repository.MovieHallRepository;

@Service
public class MovieHallService {

    private final MovieHallRepository movieHallRepository;

    public MovieHallService(MovieHallRepository movieHallRepository) {
        this.movieHallRepository = movieHallRepository;
    }


    public MovieHall create(MovieHall hall) {
        return movieHallRepository.save(hall);
    }

    public List<MovieHall> findAll() {
        return movieHallRepository.findAll();
    }


    public MovieHall findById(Long id) {
        return movieHallRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MovieHall not found with id: " + id));
    }

  
    public MovieHall update(Long id, MovieHall updatedHall) {
        MovieHall existing = findById(id);

        existing.setName(updatedHall.getName());
        existing.setLocation(updatedHall.getLocation());
        existing.setTotalRows(updatedHall.getTotalRows());
        existing.setTotalColumns(updatedHall.getTotalColumns());

        return movieHallRepository.save(existing);
    }


    public void delete(Long id) {
        MovieHall hall = findById(id);
        movieHallRepository.delete(hall);
    }
}
