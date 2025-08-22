package com.bank.BankRecommendationsProducts.Repository;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RecommendationsRepository {
    private final JdbcTemplate jdbcTemplate;

    public RecommendationsRepository(@Qualifier("recommendationsJdbcTemplate") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int getRecommendationAmount(UUID userId) {
        Integer result = jdbcTemplate.queryForObject("SELECT amount FROM transactions WHERE t.user_id = ? LIMIT 1", Integer.class, userId);
        return result != null ? result : 0;
    }
}
