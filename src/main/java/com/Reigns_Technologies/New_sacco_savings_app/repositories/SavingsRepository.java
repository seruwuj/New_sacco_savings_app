package com.Reigns_Technologies.New_sacco_savings_app.repositories;

import com.Reigns_Technologies.New_sacco_savings_app.models.Savings;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SavingsRepository extends JpaRepository<Savings, Long> {
}
