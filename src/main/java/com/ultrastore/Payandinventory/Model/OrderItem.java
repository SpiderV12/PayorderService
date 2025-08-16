package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "\"OrderItem\"")
@Data
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdOrderIteam")
    public int IdOrderIteam;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdOrder")
    public Order Order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdProduct")
    private Product Product;
}