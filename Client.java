package com.example.advisorapp.entities;

import javax.persistence.*;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 255)
    private String contactInfo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "advisor_id", nullable = false)
    private Advisor advisor;

    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true, optional = false)
    private Portfolio portfolio;

    public Client() {}

    public Client(Long clientId, String name, String contactInfo, Advisor advisor, Portfolio portfolio) {
        this.clientId = clientId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.advisor = advisor;
        this.portfolio = portfolio;
    }

    public Long getClientId() { return clientId; }
    public String getName() { return name; }
    public String getContactInfo() { return contactInfo; }
    public Advisor getAdvisor() { return advisor; }
    public Portfolio getPortfolio() { return portfolio; }

    public void setName(String name) { this.name = name; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    public void setAdvisor(Advisor advisor) { this.advisor = advisor; }
    public void setPortfolio(Portfolio portfolio) { this.portfolio = portfolio; }
}
