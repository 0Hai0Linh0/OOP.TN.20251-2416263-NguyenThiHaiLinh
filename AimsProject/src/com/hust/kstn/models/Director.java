package com.hust.kstn.models;
public class Director extends Artist {
    public Director(String name, int birth, String shortBio){
        super(name, birth, shortBio);
    }
    @Override
    public String toString(){
        return super.toString()+"\n";
    }
}
