package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "\"CategoryAttributes\"")
public class CategoryAttribute {
    @Column(name = "Id")

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    @Column(name = "Key")

    public String Key;


    @ManyToOne
    @JoinColumn(name = "CategoryId")
    private Category Category;



 }
