package com.hust.kstn.test;
import com.hust.kstn.models.DigitalVideoDisc;
import com.hust.kstn.models.Store; 

public class StoreTest {
    public static void main(String arg[]){
    	Store store=new Store();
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
		DigitalVideoDisc dvd11 = new DigitalVideoDisc("Avatar", "Science Fiction", "James Cameron", 162, 28.50);
        DigitalVideoDisc dvd12 = new DigitalVideoDisc("The Dark Knight", "Action", "Christopher Nolan", 152, 27.40);
        DigitalVideoDisc dvd13 = new DigitalVideoDisc("Pulp Fiction", "Crime", "Quentin Tarantino", 154, 24.90);
        DigitalVideoDisc dvd14 = new DigitalVideoDisc("Finding Nemo", "Animation", "Andrew Stanton", 100, 18.70);
        DigitalVideoDisc dvd15 = new DigitalVideoDisc("Shrek", "Animation", "Andrew Adamson", 90, 17.80);
        DigitalVideoDisc dvd16 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 88, 21.00);
        DigitalVideoDisc dvd17 = new DigitalVideoDisc("Forrest Gump", "Drama", "Robert Zemeckis", 142, 23.40);
        DigitalVideoDisc dvd18 = new DigitalVideoDisc("The Shawshank Redemption", "Drama", "Frank Darabont", 142, 26.80);
        DigitalVideoDisc dvd19 = new DigitalVideoDisc("Mad Max: Fury Road", "Action", "George Miller", 120, 25.20);
        DigitalVideoDisc dvd20 = new DigitalVideoDisc("Coco", "Animation", "Lee Unkrich", 105, 19.30);
        DigitalVideoDisc dvd21 = new DigitalVideoDisc("Up", "Animation", "Pete Docter", 96, 18.90);
        DigitalVideoDisc dvd22 = new DigitalVideoDisc("La La Land", "Musical", "Damien Chazelle", 128, 23.75);
        DigitalVideoDisc dvd23 = new DigitalVideoDisc("Whiplash", "Drama", "Damien Chazelle", 106, 22.40);
        DigitalVideoDisc dvd24 = new DigitalVideoDisc("Dune", "Science Fiction", "Denis Villeneuve", 155, 29.10);
        DigitalVideoDisc dvd25 = new DigitalVideoDisc("The Avengers", "Superhero", "Joss Whedon", 143, 25.90);
        DigitalVideoDisc dvd26 = new DigitalVideoDisc("Iron Man", "Superhero", "Jon Favreau", 126, 23.10);
        DigitalVideoDisc dvd27 = new DigitalVideoDisc("Toy Story", "Animation", "John Lasseter", 81, 17.50);
        DigitalVideoDisc dvd28 = new DigitalVideoDisc("Inside Out", "Animation", "Pete Docter", 95, 19.60);
        DigitalVideoDisc dvd29 = new DigitalVideoDisc("The Social Network", "Drama", "David Fincher", 120, 21.80);
        DigitalVideoDisc dvd30 = new DigitalVideoDisc("Inglourious Basterds", "War", "Quentin Tarantino", 153, 26.20);

        store.addDVD(dvd1);
		store.addDVD(dvd14);
		store.addDVD(dvd7);
		store.addDVD(dvd4);
		store.addDVD(dvd2);
		store.addDVD(dvd6);
		store.removeDVD(dvd5);
		store.addDVD(dvd1);
		store.addDVD(dvd5);
		store.removeDVD(dvd6);
		store.removeDVD(dvd4);
		store.addDVD(dvd10);
		store.addDVD(dvd9);
        store.showStore();
    }

}

/* cd "/Users/linhnguyen/Documents/GitHub/OOP.TN.20251-202416263_NguyenThiHaiLinh/AimsProject"

linhnguyen@192 AimsProject % javac -cp src src/com/hust/kstn/models/*.java src/com/hust/kstn/test/StoreTest.java

linhnguyen@192 AimsProject % java -cp src com.hust.kstn.test.StoreTest */