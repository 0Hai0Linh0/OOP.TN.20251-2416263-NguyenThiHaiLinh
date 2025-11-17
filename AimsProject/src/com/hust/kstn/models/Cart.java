package com.hust.kstn.models;

public class Cart {
	private static final int MAX_ORDER = 20;
	private int itemQuantity=0;
	private double totalCost=0;
	private DigitalVideoDisc []itemsInCart=new DigitalVideoDisc[MAX_ORDER];
	public void addDVD(DigitalVideoDisc disc) {
		if (itemQuantity<MAX_ORDER) {
			itemsInCart[itemQuantity]=disc.getInFo();
			itemsInCart[itemQuantity].setAddress(itemQuantity);
			itemQuantity++;
			System.out.println("The disc "+disc.getTitle()+" has been added sucessfully");
		}
		else {
			System.out.println("The cart is almost full");
		}
	}
	public void addDVD(DigitalVideoDisc disc1, DigitalVideoDisc disc2){
		if (itemQuantity<MAX_ORDER) {
			itemsInCart[itemQuantity]=disc1.getInFo();
			itemsInCart[itemQuantity].setAddress(itemQuantity);
			itemQuantity++;
			System.out.println("The disc "+disc1.getTitle()+ " has been added sucessfully");
		}
		else {
			System.out.println("The cart is almost full");
		}
		if (itemQuantity<MAX_ORDER) {
			itemsInCart[itemQuantity]=disc2.getInFo();
			itemsInCart[itemQuantity].setAddress(itemQuantity);
			itemQuantity++;
			System.out.println("The disc "+disc2.getTitle()+ " has been added sucessfully");
		}
		else {
			System.out.println("The cart is almost full");
		}
	}
	public void addDVD(DigitalVideoDisc ...discs){
		for (DigitalVideoDisc disc : discs){
			if (itemQuantity<MAX_ORDER) {
				itemsInCart[itemQuantity]=disc.getInFo();
				itemsInCart[itemQuantity].setAddress(itemQuantity);
				itemQuantity++;
				System.out.println("The disc "+disc.getTitle()+ " has been added sucessfully");
			}
			else {
				System.out.println("The cart is almost full");
			}			
		}
	}
	public void removeDVD(DigitalVideoDisc disc) {
		if (itemQuantity>0) {
			int d=disc.getAddress();
			disc.setAddress(9999);
			if (d==9999){
				System.out.println("The disc can't be found");
			}
			else{
				for (int i=d; i<itemQuantity-1; i++) {
					itemsInCart[i]=itemsInCart[i+1].getInFo();
				}
				itemQuantity--;
				System.out.println("The disc has been removed sucessfully");
			}
		}
		else {
			System.out.println("The cart is empty");
		}
	}
	public double calculateCost(){
		for (int i=0;i<itemQuantity;i++) {
			totalCost=totalCost+itemsInCart[i].getCost();
		}
		return totalCost;
	}
	public void print() {
		if (itemQuantity==0){
			System.out.println("Your cart is empty");
		}
		else{
			System.out.println("Total items:"+itemQuantity);		
			for (int i=0;i<itemQuantity;i++) {
				System.out.println(itemsInCart[i].toString());
			}
			System.out.println("Subtotal:"+ totalCost);
		}
	}
}
