package com.Reigns_Technologies.New_sacco_savings_app.models;

import java.time.LocalDate;

public class SharesRequest {
    private int numberOfShares;
    private double pricePerShare;
    private LocalDate date;
    private Long saccoId;  // the member ID

    // Getters and setters
    public int getNumberOfShares() {
        return numberOfShares;
    }
    public void setNumberOfShares(int numberOfShares) {
        this.numberOfShares = numberOfShares;
    }

    public double getPricePerShare() {
        return pricePerShare;
    }
    public void setPricePerShare(double pricePerShare) {
        this.pricePerShare = pricePerShare;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getSaccoId() {
        return saccoId;
    }
    public void setSaccoId(Long saccoId) {
        this.saccoId = saccoId;
    }
}
