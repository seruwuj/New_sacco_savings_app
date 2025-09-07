package com.Reigns_Technologies.New_sacco_savings_app.controllers;

import java.time.LocalDate;

public class SavingsRequest {
    private Double amount;
    private LocalDate date;
    private Long saccoId;  // The member’s Sacco ID

    // Getters & setters
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getSaccoId() { return saccoId; }
    public void setSaccoId(Long saccoId) { this.saccoId = saccoId; }
}

