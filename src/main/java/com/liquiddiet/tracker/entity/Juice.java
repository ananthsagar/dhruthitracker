package com.liquiddiet.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Juice {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(name = "juice_name")
private String juiceName;
@Column(name="ingredients")
private String ingredients;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getJuiceName() {
	return juiceName;
}
public void setJuiceName(String juiceName) {
	this.juiceName = juiceName;
}
public String getIngredients() {
	return ingredients;
}
public void setIngredients(String ingredients) {
	this.ingredients = ingredients;
}

}