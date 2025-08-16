package com.ultrastore.Payandinventory.Model;


import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;
import lombok.Data;
@Data
@Entity
@Table(name = "\"Products\"")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")

    private int Id;
    @Column(name = "NameProduct")

    private String NameProduct;
    @Column(name = "Description")

    private String Description;
    @Column(name = "Price")

    private int Price;
    @Column(name = "Count")

    private int Count;

    @Column(name = "RowVersion")

    @Version
    private byte[] RowVersion;

    @OneToOne(mappedBy = "Product", cascade = CascadeType.ALL)
    private ProductThing ProductThing;

    @OneToOne(mappedBy = "Product", cascade = CascadeType.ALL)
    private ProductDetails ProductDetails;

    @OneToMany(mappedBy = "Product", cascade = CascadeType.ALL)
    private List<AttributeValue> AttributeValues = new ArrayList<>();

    @OneToMany( mappedBy = "Product")
    private List<OrderItem> OrderItem = new ArrayList<>();


}
