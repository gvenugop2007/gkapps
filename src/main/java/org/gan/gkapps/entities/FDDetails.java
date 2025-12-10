package org.gan.gkapps.entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "fd_details")
public class FDDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "fd_master_id", nullable = false)
    private FDMaster fdMaster;

    @Column(name = "start_date", nullable = false)
    private Date startDate;

    @Column(name = "duration", nullable = false)
    private String duration;

    @Column(name = "investment_amount", nullable = false)
    private Float investmentAmount;

    @Column(name = "maturity_date", nullable = false)
    private Date maturityDate;

    @Column(name = "maturity_amount", nullable = false)
    private Date marutityAmount;


}
