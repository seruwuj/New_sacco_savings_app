package com.Reigns_Technologies.New_sacco_savings_app.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "savings")
public class Savings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // internal DB ID

    private Double amount;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "sacco_id") // renamed column
    private Member sacco; // rename field to match Sacco ID

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Member getSacco() { return sacco; }
    public void setSacco(Member sacco) { this.sacco = sacco; }
}
