package com.example.tourapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tours")
@Builder

public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Image URL is required")
    private String image;

    @NotBlank(message = "Discount percentage is required")
    private String discountInPercentage;

   @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    @Column(length = 1000)
    private String description;

    @NotBlank(message = "Duration is required")
    private String duration;

    @NotBlank(message = "Actual price is required")
    private String actualPrice;

    @NotBlank(message = "Discounted price is required")
    private String discountedPrice;

}
