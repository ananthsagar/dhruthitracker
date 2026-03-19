package com.liquiddiet.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Activity {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String activityName;
private String timeSlot;

public Long getId() { return id; }

public String getActivityName() { return activityName; }

public void setActivityName(String activityName) {
this.activityName = activityName;
}

public String getTimeSlot() { return timeSlot; }

public void setTimeSlot(String timeSlot) {
this.timeSlot = timeSlot;
}

}