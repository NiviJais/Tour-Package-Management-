package com.mapmytour.TourPackageService.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapmytour.TourPackageService.entity.Tour;

public interface TourRepository extends JpaRepository<Tour, Long>{
	
	List<Tour> findByLocation(String location);
}
