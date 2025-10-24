package com.mock.TechnicalRound.repository;

import com.mock.TechnicalRound.entity.Actor;
import com.mock.TechnicalRound.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    // ✅ Match partial titles (case-insensitive)
    @Query("SELECT DISTINCT a FROM Movie m JOIN m.actors a WHERE LOWER(m.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Actor> findActorsByMovieTitle(@Param("title") String title);
}
