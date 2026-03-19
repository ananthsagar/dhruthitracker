package com.liquiddiet.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Shot {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(name="shot_name")
private String shotName;
private String ingredients;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getShotName() {
	return shotName;
}
public void setShotName(String shotName) {
	this.shotName = shotName;
}
public String getIngredients() {
	return ingredients;
}
public void setIngredients(String ingredients) {
	this.ingredients = ingredients;
}

}