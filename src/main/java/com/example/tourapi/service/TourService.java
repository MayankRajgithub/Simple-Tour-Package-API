package com.example.tourapi.service;

import com.example.tourapi.entity.Tour;

import java.util.List;

public interface TourService {
    Tour createTour(Tour tour);
    List<Tour> getAllTours();
    Tour getTourById(Long id);
}
