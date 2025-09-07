package com.Reigns_Technologies.New_sacco_savings_app.controllers;

import com.Reigns_Technologies.New_sacco_savings_app.models.Savings;
import com.Reigns_Technologies.New_sacco_savings_app.models.Member;
import com.Reigns_Technologies.New_sacco_savings_app.repositories.SavingsRepository;
import com.Reigns_Technologies.New_sacco_savings_app.repositories.MemberRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/savings")
public class SavingsController {

    private final SavingsRepository savingsRepository;
    private final MemberRepository memberRepository;

    public SavingsController(SavingsRepository savingsRepository, MemberRepository memberRepository) {
        this.savingsRepository = savingsRepository;
        this.memberRepository = memberRepository;
    }

    // Get all savings
    @GetMapping
    public List<Savings> getAllSavings() {
        return savingsRepository.findAll();
    }

    // Add new savings
    @PostMapping
    public Savings addSavings(@RequestBody SavingsRequest request) {
        if (request.getSaccoId() == null) {
            throw new RuntimeException("Sacco ID cannot be null");
        }

        // Find the member by saccoId
        Member saccoMember = memberRepository.findById(request.getSaccoId())
                .orElseThrow(() -> new RuntimeException("Member not found with Sacco ID " + request.getSaccoId()));

        // Create and save the Savings record
        Savings savings = new Savings();
        savings.setAmount(request.getAmount());
        savings.setDate(request.getDate());
        savings.setSacco(saccoMember);

        return savingsRepository.save(savings);
    }

    // Get savings by ID
    @GetMapping("/{id}")
    public Savings getSavingsById(@PathVariable Long id) {
        return savingsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Savings record not found with id " + id));
    }

    // Delete savings by ID
    @DeleteMapping("/{id}")
    public void deleteSavings(@PathVariable Long id) {
        savingsRepository.deleteById(id);
    }
}
