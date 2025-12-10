package org.gan.gkapps.entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "fd_master")
public class FDMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "fd_no", nullable = false, unique = true)
    private String fdNo;

    @ManyToOne
    @JoinColumn(name = "fd_type_id", nullable = false)
    private FdType fdType;

    @Column(name = "start_date", nullable = false)
    private Date startDate;

    @Column(name = "active", nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private boolean active;

    public FDMaster() {}

    public FDMaster(String fdNo, FdType fdType, Date startDate, boolean active) {
        this.fdNo = fdNo;
        this.fdType = fdType;
        this.startDate = startDate;
        this.active = active;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFdNo() {
        return fdNo;
    }

    public void setFdNo(String fdNo) {
        this.fdNo = fdNo;
    }

    public FdType getFdType() {
        return fdType;
    }

    public void setFdType(FdType fdType) {
        this.fdType = fdType;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}
