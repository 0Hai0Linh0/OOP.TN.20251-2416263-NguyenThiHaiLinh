package com.hust.kstn.models;
public class Director {
    private String name;
    private int birth;
    private String shortBio;
    public Director(String name, int birth, String shortBio){
        this.name=name;
        this.birth=birth;
        this.shortBio=shortBio;
    }
    @Override
    public String toString(){
        return this.name+" ("+this.birth+","+this.shortBio+").\n";
    }
}
