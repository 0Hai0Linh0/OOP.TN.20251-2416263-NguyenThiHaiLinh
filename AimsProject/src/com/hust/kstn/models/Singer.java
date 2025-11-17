package com.hust.kstn.models;
public class Singer extends Artist {
    public Singer(String name, int birth, String shortBio){
        super(name, birth, shortBio);
    }
    @Override
    public String toString(){
        return super.toString()+"\n";
    }
}
