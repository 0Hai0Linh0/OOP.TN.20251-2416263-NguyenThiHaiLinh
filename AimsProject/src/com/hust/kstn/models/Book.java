package com.hust.kstn.models;
import java.util.ArrayList;
import java.util.List;
public class Book extends Media {
    private static int nbBook=0;
	private List <BookAuthor> authors=new ArrayList<>();
	private int numberOfTokens;
	private String iD;
    public Book(String title, double cost, String type, int numberOfTokens, List<BookAuthor> authors){
        super(title, cost, type);
        this.numberOfTokens=numberOfTokens;
        this.authors=authors;
        this.iD=String.format("B%03d",nbBook);
		nbBook++;
    }
    @Override
    public String toString(){
        return "Book ["+ this.iD+"]"+super.toString()+"["+ this.numberOfTokens+"]"+"\n Authors:"+this.authors.toString();
    }
    public void showBook(){
        System.out.println(this.toString());
    }
}
