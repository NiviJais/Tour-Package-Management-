package com.mapmytour.TourPackageService.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapmytour.TourPackageService.entity.Tour;
import com.mapmytour.TourPackageService.service.interfaces.TourService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/tours")
@Slf4j
@RequiredArgsConstructor
public class TourController {
	
	private final TourService tourService;
	
	@PostMapping
	public ResponseEntity<Tour> createTourPackage(@RequestBody Tour tour) {
		log.info("Recieving req : {}",tour);
		
		return ResponseEntity.ok(tourService.createTour(tour));
	}
	
	@GetMapping
	public ResponseEntity<List<Tour>> getToursPackages(){
		return ResponseEntity.ok(tourService.getAllTourPackageList());
	}
	
	@GetMapping(params = "id")
	public ResponseEntity<Tour> getTourById(@RequestParam Long id){
		return ResponseEntity.ok(tourService.getTourById(id));
	}
	
	@GetMapping(params = "location")
	public ResponseEntity<List<Tour>> getTourByLocation(@RequestParam String location){
		return ResponseEntity.ok(tourService.getToursByLocation(location));
	}
}
