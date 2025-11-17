package com.hust.kstn.models;
public class BookAuthor extends Artist {
    public BookAuthor(String name, int birth, String shortBio){
        super(name, birth, shortBio);
    }
    @Override
    public String toString(){
        return super.toString()+"/n";
    }
}
