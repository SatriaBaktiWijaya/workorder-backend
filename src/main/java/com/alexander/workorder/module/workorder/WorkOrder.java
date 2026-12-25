package com.alexander.workorder.module.workorder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "work_orders")
public class WorkOrder {

    @Id
    @Column(length = 20)
    private String id;

    @Column(nullable = false, length = 100)
    private String pelanggan;

    @Column(nullable = false, length = 100)
    private String barang;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(nullable = false)
    private double biaya;

    public WorkOrder() {
    }

    public WorkOrder(String id, String pelanggan, String barang, String status, double biaya) {
        this.id = id;
        this.pelanggan = pelanggan;
        this.barang = barang;
        this.status = status;
        this.biaya = biaya;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(String pelanggan) {
        this.pelanggan = pelanggan;
    }

    public String getBarang() {
        return barang;
    }

    public void setBarang(String barang) {
        this.barang = barang;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getBiaya() {
        return biaya;
    }

    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }
}
