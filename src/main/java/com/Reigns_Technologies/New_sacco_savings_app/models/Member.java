package com.Reigns_Technologies.New_sacco_savings_app.models;

import jakarta.persistence.*;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)   // name is required
    private String name;

    @Column(nullable = false, unique = true)  // phone is required & unique
    private String phone;

    @Column(nullable = false)   // address is required
    private String address;

    private Integer age;

    private Double shares;
    private Double savingsAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)   // gender is required
    private Gender gender;

    // 🔹 Constructors
    public Member() {}

    public Member(Long id, String name, String phone, String address, Integer age, Double shares, Double savingsAmount, Gender gender) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.age = age;
        this.shares = shares;
        this.savingsAmount = savingsAmount;
        this.gender = gender;
    }

    // 🔹 Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Double getShares() { return shares; }
    public void setShares(Double shares) { this.shares = shares; }

    public Double getSavingsAmount() { return savingsAmount; }
    public void setSavingsAmount(Double savingsAmount) { this.savingsAmount = savingsAmount; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
}
