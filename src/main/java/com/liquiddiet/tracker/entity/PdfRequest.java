package com.liquiddiet.tracker.entity;

import java.util.List;

public class PdfRequest {
    private String date;
    private List<String> juices;
    private List<String> shots;
    private List<CompletedActivity> activities;
    // getters and setters
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public List<String> getJuices() {
		return juices;
	}
	public void setJuices(List<String> juices) {
		this.juices = juices;
	}
	public List<String> getShots() {
		return shots;
	}
	public void setShots(List<String> shots) {
		this.shots = shots;
	}
	public List<CompletedActivity> getActivities() {
		return activities;
	}
	public void setActivities(List<CompletedActivity> activities) {
		this.activities = activities;
	}
}