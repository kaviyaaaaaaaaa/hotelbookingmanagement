package com.cozyhavenstay.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private String amenities;  // e.g., "WiFi, Pool, Parking"

    // Foreign key → Hotel Owner
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;


    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAmenities() { return amenities; }
    public void setAmenities(String amenities) { this.amenities = amenities; }

    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }
}
