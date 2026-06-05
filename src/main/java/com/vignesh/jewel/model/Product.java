package com.vignesh.jewel.model;

import jakarta.persistence.*;
import java.util.List;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double price;

    private String category;

    private String image;
    private String whatsappNumber;
    private boolean stock = true;

    public List<ProductMedia> getMediaList() {
        return mediaList;
    }

    public void setMediaList(List<ProductMedia> mediaList) {
        this.mediaList = mediaList;
    }

    @OneToMany(mappedBy = "product",
            cascade = CascadeType.ALL)
    private List<ProductMedia> mediaList;

    @Column(length = 3000)
    private String description;

    public Product() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public boolean isStock() {
        return stock;
    }

    public void setStock(boolean stock) {
        this.stock = stock;
    }
    public void setId(Long id) {
        this.id = id;
    }

}