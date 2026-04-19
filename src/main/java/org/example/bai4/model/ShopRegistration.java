package org.example.bai4.model;

import java.io.Serializable;

public class ShopRegistration implements Serializable {
    private String fullname;
    private String email;
    private String shopName;
    private String address;

    // Getters và Setters
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
