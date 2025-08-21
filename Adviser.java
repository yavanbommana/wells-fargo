package com.example.advisorapp.entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "advisors")
public class Advisor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long advisorId;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 255)
    private String contactInfo;

    @OneToMany(mappedBy = "advisor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Client> clients = new ArrayList<>();

    // JPA requires a no-arg constructor
    public Advisor() {}

    // All-args constructor (initialize all instance variables; pass null for ID when creating)
    public Advisor(Long advisorId, String name, String contactInfo, List<Client> clients) {
        this.advisorId = advisorId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.clients = (clients != null) ? clients : new ArrayList<>();
    }

    // Getters (no setter for ID)
    public Long getAdvisorId() { return advisorId; }
    public String getName() { return name; }
    public String getContactInfo() { return contactInfo; }
    public List<Client> getClients() { return clients; }

    // Setters (no setter for ID)
    public void setName(String name) { this.name = name; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    public void setClients(List<Client> clients) {
        this.clients = (clients != null) ? clients : new ArrayList<>();
    }
}
