package com.mapmytour.TourPackageService.service.interfaces;

import java.util.List;

import com.mapmytour.TourPackageService.entity.Tour;

public interface TourService {

	public Tour createTour(Tour tour);

	public List<Tour> getAllTourPackageList();

	public Tour getTourById(Long id);

	public List<Tour> getToursByLocation(String location);

}
