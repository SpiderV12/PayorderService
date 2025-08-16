package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "\"Categories\"")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")

    private int Id;
    @Column(name = "NameCategory")

    public String NameCategory;

    @OneToMany(mappedBy = "Category", cascade = CascadeType.ALL)
    private List<CategoryAttribute> Attributes = new ArrayList<>();

    // getters and setters
}
