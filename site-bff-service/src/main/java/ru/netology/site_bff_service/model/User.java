package ru.netology.site_bff_service.model;

public class User {
    private Long id;
    private String fullName;
    private String deliveryAddress;
    private String phone;
    private String email;

    public User() {
    }

    public User(Long id, String fullName, String deliveryAddress, String phone, String email) {
        this.id = id;
        this.fullName = fullName;
        this.deliveryAddress = deliveryAddress;
        this.phone = phone;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}