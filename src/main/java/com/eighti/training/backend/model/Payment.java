package com.eighti.training.backend.model;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String method;   // QR, CASH

    @Column(nullable = false)
    private String status;   // PENDING, PAID, FAILED

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public Payment(){
    }

    public Payment(Order order, Double amount, String method, String status){
        this.order = order;
        this.amount = amount;
        this.method = method;
        this.status = status;
    }

    //Timestamps
    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

    public void markPaid(){
        this.status = "PAID";
        this.paidAt = LocalDateTime.now();
    }

    //Getters and Setters
    public Long getId(){
        return id;
    }

    public Order getOrder(){
        return order;
    }
     public void setOrder(Order order){
        this.order = order;
     }

     public Double getAmount(){
        return amount;
     }

     public void setAmount(Double amount){
        this.amount = amount;
     }

     public String getMethod(){
        return method;
     }

     public void setMethod(String method){
        this.method = method;
     }
     public String getStatus(){
        return status;
     }

     public void setStatus(String status){
        this.status = status;
     }

     public LocalDateTime getCreatedAt(){
        return createdAt;
     }

     public LocalDateTime getPaidAt(){
         return paidAt;
     }

     public LocalDateTime getUpdatedAt(){
        return updatedAt;
     }
}
