package com.hust.kstn.models;
public class Track {
    private String title;
    private double length;
    public double getterLength(){
        return this.length;
    }
    public Track(String title, double length){
    this.title=title;
    this.length=length;
    }
    @Override
    public String toString(){
        return this.title+" ("+this.length+").\n";
    }

}
