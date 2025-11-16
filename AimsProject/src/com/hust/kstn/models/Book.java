package com.hust.kstn.models;
import java.util.ArrayList;
import java.util.List;
public class Book {
    private String title;
	private String type;
	private List <BookAuthor> authors=new ArrayList<>();
	private int numberOfTokens;
	private String iD;
	private double cost;
    public Book(String title, double cost, String type, int numberOfTokens, List<BookAuthor> authors){
        this.title=title;
        this.cost=cost;
        this.type=type;
        this.numberOfTokens=numberOfTokens;
        this.authors=authors;
    }
    @Override
    public String toString(){
        return "Book ["+ this.iD+"]"+"["+ this.title+"]"+"["+ this.cost+"]"+"["+ this.type+"]"+"["+ this.numberOfTokens+"]"+"\n Authors:"+this.authors.toString();
    }
    public void showBook(){
        System.out.println(this.toString());
    }
}
