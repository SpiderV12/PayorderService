package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "\"ProductThing\"")
public class ProductThing {
    @Column(name = "ProductId")

    @Id
    private int IdProduct;
    @Column(name = "ImageURL")

    public String ImageURL;

    @MapsId
    @OneToOne
    @JoinColumn(name = "IdProduct")
    private Product Product;

    // getters and setters
}
