package com.Reigns_Technologies.New_sacco_savings_app.repositories;

import com.Reigns_Technologies.New_sacco_savings_app.models.Member;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<Member, Long> → Entity: Member, Primary Key type: Long
public interface MemberRepository extends JpaRepository<Member, Long> {
    // You can add custom query methods here if needed
}


