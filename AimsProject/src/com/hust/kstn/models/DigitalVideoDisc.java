package com.hust.kstn.models;

public class DigitalVideoDisc extends Disc {
	private static int nbDigitalVideoDiscs = 0;
	private String director;
	private String iD;
	private int address=9999;
	public void setAddress(int address) {
		this.address = address;
	}
	public int getAddress() {
		return address;
	}
	public DigitalVideoDisc getInFo() {
		return this;
	}
	public DigitalVideoDisc(String title, String type, String director, double totalLength, double cost) {
		super(title, cost, type, totalLength);
		this.director = director;		
		this.iD=String.format("DVD%03d",nbDigitalVideoDiscs);
		nbDigitalVideoDiscs++;
	}
	@Override
	public String toString(){
		return "DVD"+"["+this.iD+"]"+super.toString()+"["+this.director+"]";
	}
}
