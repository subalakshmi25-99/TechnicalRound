package com.mock.TechnicalRound.repository;

import com.mock.TechnicalRound.entity.Financial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinancialRepository extends JpaRepository<Financial, Integer> {
}
