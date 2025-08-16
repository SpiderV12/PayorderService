package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "\"ProductDetails\"")
public class ProductDetails {
    @Column(name = "ProductId")

    @Id
    private int ProductId;
    @Column(name = "Brand")

    public String Brand;


    @MapsId
    @OneToOne
    @JoinColumn(name = "ProductId")
    private Product Product;

    @OneToOne
    @JoinColumn(name = "CategoryId")
    private Category Category;

    // getters and setters
}

