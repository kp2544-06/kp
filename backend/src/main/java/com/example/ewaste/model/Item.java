package com.example.ewaste.model;


import jakarta.persistence.*;


@Entity
@Table(name = "items")
public class Item {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String name;
private String category; // e.g. mobile, battery, pcb


@Column(length = 2000)
private String description;


@Column(length = 2000)
private String recycleInstructions;


// constructors, getters, setters
public Item() {}


public Item(String name, String category, String description, String recycleInstructions) {
this.name = name;
this.category = category;
this.description = description;
this.recycleInstructions = recycleInstructions;
}


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getName() { return name; }
public void setName(String name) { this.name = name; }


public String getCategory() { return category; }
public void setCategory(String category) { this.category = category; }


public String getDescription() { return description; }
public void setDescription(String description) { this.description = description; }


public String getRecycleInstructions() { return recycleInstructions; }
public void setRecycleInstructions(String recycleInstructions) { this.recycleInstructions = recycleInstructions; }
}