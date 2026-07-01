package com.btp.javaapp.model;

public class Vendor {

    private String id;
    private String name;
    private String contact;
    private String description;

    public Vendor() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // public String getContact() {
    // return contact;
    // }

    // public void setContact(String contact) {
    // this.contact = contact;
    // }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}