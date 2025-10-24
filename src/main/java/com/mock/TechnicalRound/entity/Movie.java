package com.mock.TechnicalRound.entity;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer movieId;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Industry is required")
    private String industry;

    @Min(value = 1900, message = "Release year must be after 1900")
    @Max(value = 2100, message = "Release year seems invalid")
    private int releaseYear;

    @DecimalMin(value = "0.0", inclusive = true, message = "IMDb rating must be at least 0")
    @DecimalMax(value = "10.0", inclusive = true, message = "IMDb rating cannot exceed 10")
    private double imdbRating;

    @NotBlank(message = "Studio is required")
    private String studio;

    @NotNull(message = "Language is required")
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "language_id")
    private Language language;

    @Valid
    @NotEmpty(message = "At least one actor is required")
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "movie_actor",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private List<Actor> actors;

    @Valid
    @OneToOne(mappedBy = "movie", cascade = CascadeType.ALL)
    private Financial financial;
}
