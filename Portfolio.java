package com.example.advisorapp.entities;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "portfolios")
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long portfolioId;

    @OneToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false, unique = true)
    private Client client;

    @Column(nullable = false)
    private LocalDate createdDate;

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Security> securities = new ArrayList<>();

    public Portfolio() {}

    public Portfolio(Long portfolioId, Client client, LocalDate createdDate, List<Security> securities) {
        this.portfolioId = portfolioId;
        this.client = client;
        this.createdDate = createdDate;
        this.securities = (securities != null) ? securities : new ArrayList<>();
    }

    public Long getPortfolioId() { return portfolioId; }
    public Client getClient() { return client; }
    public LocalDate getCreatedDate() { return createdDate; }
    public List<Security> getSecurities() { return securities; }

    public void setClient(Client client) { this.client = client; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    public void setSecurities(List<Security> securities) {
        this.securities = (securities != null) ? securities : new ArrayList<>();
    }
}
