package com.hust.kstn.models;
public class Media {
    private String title;
    private double cost;
    private String type;
    public Media(String title, double cost, String type) {
    this.title = title;
    this.cost = cost;
    this.type = type;
    }
    public double getCost() {
		return cost;
	}
    public String getTitle() {
		return title;
	}
    @Override
    public String toString() {
    return "Media"
    + "[" + this.title + "]"
    + "[" + this.cost + "]"
    + "[" + this.type + "]";
    }
}
