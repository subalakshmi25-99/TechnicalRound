package com.mock.TechnicalRound.repository;

import com.mock.TechnicalRound.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LanguageRepository extends JpaRepository<Language, Integer> {
}
