package com.eighti.training.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "dining_tables")
@Getter
@Setter
@NoArgsConstructor
public class DiningTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private int tableNumber;

    @Enumerated(EnumType.STRING)
    private TableStatus status;

    @OneToOne(mappedBy = "diningTable")
    @JsonIgnore
    private Cart cart;

    @OneToMany(mappedBy = "diningTable")
    private List<Order> orders;

    private LocalDateTime createdAt;

    @PrePersist
    void onCreate(){
        createdAt = LocalDateTime.now();
    }

    public enum TableStatus {
        AVAILABLE,
        OCCUPIED
    }
}
