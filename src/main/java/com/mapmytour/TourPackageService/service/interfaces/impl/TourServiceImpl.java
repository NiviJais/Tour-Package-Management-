package com.mapmytour.TourPackageService.service.interfaces.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mapmytour.TourPackageService.entity.Tour;
import com.mapmytour.TourPackageService.repository.TourRepository;
import com.mapmytour.TourPackageService.service.interfaces.TourService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class TourServiceImpl implements TourService {
	
	private final TourRepository tourRepo;
	
	@Override
	public Tour createTour(Tour tour) {
		
		log.info("Receving req in serviec , tour : {}", tour);
		
		return tourRepo.save(tour);
		
	}

	@Override
	public List<Tour> getAllTourPackageList() {
		return tourRepo.findAll();
	}

	@Override
	public Tour getTourById(Long id) {
		return tourRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Tour not found with id: " + id));
	}

	@Override
	public List<Tour> getToursByLocation(String location) {
	    return tourRepo.findByLocation(location);
	}


}
