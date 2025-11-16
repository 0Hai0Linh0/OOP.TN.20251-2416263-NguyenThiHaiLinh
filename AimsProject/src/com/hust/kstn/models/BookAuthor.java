package com.hust.kstn.models;
public class BookAuthor {
    private String name;
    private int birth;
    private String shortBio;
    public BookAuthor(String name, int birth, String shortBio){
        this.name=name;
        this.birth=birth;
        this.shortBio=shortBio;
    }
    @Override
    public String toString(){
        return this.name+" ("+this.birth+","+this.shortBio+").\n";
    }
}
