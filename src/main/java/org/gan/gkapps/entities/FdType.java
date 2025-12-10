package org.gan.gkapps.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "fd_type")
public class FdType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "bank", nullable = false)
    private String bank;

    @Enumerated(EnumType.STRING)
    @Column(name = "interest_frequency", nullable = false)
    private InterestFrequency interestFrequency;

    public FdType() {}

    public FdType(String name, String bank, InterestFrequency interestFrequency) {
        this.name = name;
        this.bank = bank;
        this.interestFrequency = interestFrequency;
    }

    @Override
    public String toString() {
        return "FD Type: " + name + " | Bank: " + bank + " | Interest Frequency: " + interestFrequency;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public InterestFrequency getInterestFrequency() {
        return interestFrequency;
    }

    public void setInterestFrequency(InterestFrequency interestFrequency) {
        this.interestFrequency = interestFrequency;
    }


}
