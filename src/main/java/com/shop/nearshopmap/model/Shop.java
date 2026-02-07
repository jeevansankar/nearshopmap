package com.shop.nearshopmap.model;

import jakarta.persistence.*;

@Entity
@Table(name = "shop")
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String street;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "top_sale")
    private Boolean topSale;

    private Boolean open;
    private Double rating;
    private Double distance;

    public Shop() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStreet() {
        return street;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Boolean getTopSale() {
        return topSale;
    }

    public Boolean getOpen() {
        return open;
    }

    public Double getRating() {
        return rating;
    }

    public Double getDistance() {
        return distance;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setTopSale(Boolean topSale) {
        this.topSale = topSale;
    }

    public void setOpen(Boolean open) {
        this.open = open;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }
}
