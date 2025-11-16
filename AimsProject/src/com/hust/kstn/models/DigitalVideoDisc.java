package com.hust.kstn.models;

public class DigitalVideoDisc {
	private static int nbDigitalVideoDiscs = 0;
	private String title;
	private String type;
	private String director;
	private double length;
	private String iD;
	private double cost;
	private int address=9999;
	public String getTitle() {
		return title;
	}
	public String getType() {
		return type;
	}
	public String getDirector() {
		return director;
	}
	public double getLength() {
		return length;
	}
	public String getID() {
		return iD;
	}
	public double getCost() {
		return cost;
	}
	public void setAddress(int address) {
		this.address = address;
	}
	public int getAddress() {
		return address;
	}
	public DigitalVideoDisc getInFo() {
		return this;
	}
	public DigitalVideoDisc(String title, String type, String director, double length, double cost) {
		this.title = title;
		this.type = type;
		this.cost = cost;
		this.director = director;		
		this.length=length;
		this.iD=String.format("DVD%03d",nbDigitalVideoDiscs);
		nbDigitalVideoDiscs++;
	}
	@Override
	public String toString(){
		return "DVD"+"["+this.iD+"]"+"["+this.title+"]"+"["+this.cost+"]"+"["+this.director+"]"+"["+this.length+"]"+"["+this.type+"]";
	}
}
