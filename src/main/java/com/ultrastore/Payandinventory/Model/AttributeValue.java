package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "\"AttributeValues\"")
public class AttributeValue {
    @Column(name = "Id")

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;


    @ManyToOne
    @JoinColumn(name = "CategoryAttributeId")
    private CategoryAttribute CategoryAttribute;


    @ManyToOne
    @JoinColumn(name = "ProductId")
    private Product Product;
    @Column(name = "Value")

    public String Value;

    // getters and setters
}
