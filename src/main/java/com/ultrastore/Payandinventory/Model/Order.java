package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "\"Orders\"")
@Data
@NoArgsConstructor
public class Order {
    @Id
    @Column(name = "IdOrder")
    private String IdOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdUser")
    private User User;

    @OneToMany(mappedBy = "Order", cascade = CascadeType.ALL)
    private List<OrderItem> OrderItems = new ArrayList<>();
}