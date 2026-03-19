package com.liquiddiet.tracker.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class DailyTracking {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(name="activity_id")
private Long activityId;

private boolean completed;

private LocalDate date;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public Long getActivityId() {
	return activityId;
}

public void setActivityId(Long activityId) {
	this.activityId = activityId;
}

public boolean isCompleted() {
	return completed;
}

public void setCompleted(boolean completed) {
	this.completed = completed;
}

public LocalDate getDate() {
	return date;
}

public void setDate(LocalDate date) {
	this.date = date;
}

}