package com.Reigns_Technologies.New_sacco_savings_app.repositories;


import com.Reigns_Technologies.New_sacco_savings_app.models.Shares;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SharesRepository extends JpaRepository<Shares, Long> {
    boolean existsBySaccoId(Long saccoId);  // ✅ check uniqueness by saccoId
}
