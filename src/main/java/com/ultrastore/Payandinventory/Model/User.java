package com.ultrastore.Payandinventory.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "\"AspNetUsers\"")
@Data
public class User {

    @Id
    @Column(name = "Id")
    private String Id;

    @Column(name = "UserName")
    private String UserName;

    @Column(name = "NormalizedUserName")
    private String NormalizedUserName;

    @Column(name = "Email")
    private String Email;

    @Column(name = "NormalizedEmail")
    private String NormalizedEmail;

    @Column(name = "EmailConfirmed")
    private boolean EmailConfirmed;

    @Column(name = "PasswordHash")
    private String PasswordHash;

    @Column(name = "SecurityStamp")
    private String SecurityStamp;

    @Column(name = "ConcurrencyStamp")
    private String ConcurrencyStamp;

    @Column(name = "PhoneNumber")
    private String PhoneNumber;

    @Column(name = "PhoneNumberConfirmed")
    private boolean PhoneNumberConfirmed;

    @Column(name = "TwoFactorEnabled")
    private boolean TwoFactorEnabled;
    @Column(name = "LockoutEnd")

    private OffsetDateTime LockoutEnd;

    @Column(name = "LockoutEnabled")
    private boolean LockoutEnabled;

    @Column(name = "AccessFailedCount")
    private int AccessFailedCount;

    @OneToMany(mappedBy = "User" , cascade = CascadeType.ALL)
    private List<Order> Oreders = new ArrayList<>();

    @OneToMany(mappedBy = "User" , cascade = CascadeType.ALL)
    private List<Address> Address = new ArrayList<>();
}



