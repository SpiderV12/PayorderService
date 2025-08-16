package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "\"Address\"")
@Data
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AddressID")
    public int AddressID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdUser")
    public User User;


    @Column(name = "Phone")
    public String Phone;

    @Column(name = "AddressLine1")
    public String AddressLine1;

    @Column(name = "City")
    public String City;

    @Column(name = "State")
    public String State;

    @Column(name = "Country")
    public String Country;

    @Column(name = "PostalCode")
    public String PostalCode;
}
