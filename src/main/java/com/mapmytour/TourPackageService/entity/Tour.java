package com.mapmytour.TourPackageService.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Tour")
public class Tour {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String image;
    private String discountInPercentage;
    private String title;
    private String location;
    private String description;
    private String duration;
    private String actualPrice;
    private String discountedPrice;
}
