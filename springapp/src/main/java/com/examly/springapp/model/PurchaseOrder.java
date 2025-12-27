package com.examly.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
public class PurchaseOrder {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int purchaseOrderId;
    private String orderNumber;
    private String status;
    private LocalDateTime orderDate;

    @ManyToOne
    @JoinColumn(name="supplier_id")
    private Supplier supplier;

    public PurchaseOrder()
    {}

    public PurchaseOrder(int purchaseOrderId,String orderNumber,LocalDateTime orderDate,String status,Supplier supplier)
    {
        this.purchaseOrderId=purchaseOrderId;
        this.orderNumber=orderNumber;
        this.orderDate=orderDate;
        this.status=status;
        this.supplier=supplier;
    }

    public int getPurchaseOrderId() {
        return purchaseOrderId;
    }

    public void setPurchaseOrderId(int purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    

}