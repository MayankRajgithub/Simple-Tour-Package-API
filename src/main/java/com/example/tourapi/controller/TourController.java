package com.example.tourapi.controller;


import com.example.tourapi.entity.Tour;
import com.example.tourapi.service.TourService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")

public class TourController {

    private final TourService tourService;

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tour createTour(@Valid @RequestBody Tour tour) {
        return tourService.createTour(tour);
    }


    @GetMapping
    public List<Tour> getAllTours() {
        return tourService.getAllTours();
    }


    @GetMapping("/{id}")
    public Tour getTourById(@PathVariable Long id) {
        return tourService.getTourById(id);

    }
}
