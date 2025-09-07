package com.Reigns_Technologies.New_sacco_savings_app.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "shares")
public class Shares {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // primary key

    private Integer numberOfShares;
    private Double pricePerShare;
    private Double totalCapital;
    private LocalDate date;

    private Long saccoId;  // ✅ link to Member by ID only

    public Shares() {}

    // Auto-calc totalCapital
    @PrePersist
    @PreUpdate
    public void calculateTotalCapital() {
        if (numberOfShares != null && pricePerShare != null) {
            this.totalCapital = numberOfShares * pricePerShare;
        }
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getNumberOfShares() { return numberOfShares; }
    public void setNumberOfShares(Integer numberOfShares) { this.numberOfShares = numberOfShares; }

    public Double getPricePerShare() { return pricePerShare; }
    public void setPricePerShare(Double pricePerShare) { this.pricePerShare = pricePerShare; }

    public Double getTotalCapital() { return totalCapital; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getSaccoId() { return saccoId; }
    public void setSaccoId(Long saccoId) { this.saccoId = saccoId; }
}
