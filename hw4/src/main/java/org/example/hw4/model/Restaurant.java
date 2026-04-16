package org.example.hw4.model;

public class Restaurant {

    private String fullName;
    private String email;
    private String shopName;
    private String description;

    public Restaurant() {
    }

    public Restaurant(String fullName, String email, String shopName, String description) {
        this.fullName = fullName;
        this.email = email;
        this.shopName = shopName;
        this.description = description;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}