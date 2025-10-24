package com.mock.TechnicalRound.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "financials")
public class Financial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer financialId;

    @Min(value = 1, message = "Budget must be greater than 0")
    private double budget;

    @Min(value = 0, message = "Revenue cannot be negative")
    private double revenue;

    @NotBlank(message = "Unit is required")
    private String unit;

    @NotBlank(message = "Currency is required")
    private String currency;
    // One-to-one relationship with Movie
    @OneToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "movieId")
    private Movie movie;
}

