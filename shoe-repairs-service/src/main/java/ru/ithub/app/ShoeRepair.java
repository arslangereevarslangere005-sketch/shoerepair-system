package ru.ithub.app;

import jakarta.persistence.*;

@Entity
@Table(name = "shoe_repairs")
public class ShoeRepair {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @Column(name = "shoe_type")
    private String shoeType;

    private String work;

    private Double price;

    private Boolean ready;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public String getShoeType() { return shoeType; }
    public void setShoeType(String shoeType) { this.shoeType = shoeType; }

    public String getWork() { return work; }
    public void setWork(String work) { this.work = work; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Boolean getReady() { return ready; }
    public void setReady(Boolean ready) { this.ready = ready; }
}
