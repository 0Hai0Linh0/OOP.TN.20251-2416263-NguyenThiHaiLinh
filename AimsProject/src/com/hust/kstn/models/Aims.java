package com.hust.kstn.models;

public class Aims {
	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		Cart cart=new Cart();
		DigitalVideoDisc dvd1 = new DigitalVideoDisc("Spirited Away", "Animation", "Hayao Miyazaki", 125, 23.60);
		DigitalVideoDisc dvd2 = new DigitalVideoDisc("Gladiator", "Action", "Ridley Scott", 155, 22.30);
		DigitalVideoDisc dvd3 = new DigitalVideoDisc("The Matrix", "Action", "Lana Wachowski", 136, 22.50);
		DigitalVideoDisc dvd4 = new DigitalVideoDisc("Inception", "Science Fiction", "Christopher Nolan", 148, 27.99);
		DigitalVideoDisc dvd5 = new DigitalVideoDisc("Frozen", "Animation", "Chris Buck", 102, 19.75);
		DigitalVideoDisc dvd6 = new DigitalVideoDisc("Avengers: Endgame", "Superhero", "Anthony Russo", 181, 29.95);
		DigitalVideoDisc dvd7 = new DigitalVideoDisc("Titanic", "Romance", "James Cameron", 195, 21.45);
		DigitalVideoDisc dvd8 = new DigitalVideoDisc("Interstellar", "Science Fiction", "Christopher Nolan", 169, 26.90);
		DigitalVideoDisc dvd9 = new DigitalVideoDisc("The Godfather", "Crime", "Francis Ford Coppola", 175, 24.50);
		DigitalVideoDisc dvd10 = new DigitalVideoDisc("Jurassic Park", "Adventure", "Steven Spielberg", 127, 20.75);
		cart.addDVD(dvd1);
		cart.addDVD(dvd5);
		cart.addDVD(dvd7);
		cart.addDVD(dvd4);
		cart.addDVD(dvd2);
		cart.addDVD(dvd6);
		double d= cart.calculateCost();
		System.out.println("chi phí là:"+d);
		cart.removeDVD(dvd5);
		cart.addDVD(dvd1);
		cart.addDVD(dvd5);
		cart.removeDVD(dvd6);
		cart.removeDVD(dvd4);
		cart.addDVD(dvd10);
		cart.addDVD(dvd9);
		cart.addDVD(dvd8);
		cart.addDVD(dvd4);
		cart.addDVD(dvd6);
		cart.addDVD(dvd6);
		cart.print();
	}
}
