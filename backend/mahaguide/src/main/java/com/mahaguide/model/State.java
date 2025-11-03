package com.mahaguide.model;

import jakarta.persistence.*;

@Entity
@Table(name = "states")
public class State {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private String image; // store image URL or relative path

    @Column(name = "is_active")
    private boolean isActive;

    public State() {}

    public State(String name, String title, String description, String image, boolean isActive) {
        this.name = name;
        this.title = title;
        this.description = description;
        this.image = image;
        this.isActive = isActive;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
