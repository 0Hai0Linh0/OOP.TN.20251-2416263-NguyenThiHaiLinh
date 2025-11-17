package com.hust.kstn.models;
public class Disc extends Media {
    private double totalLength;
    public Disc(String title, double cost, String type,double totalLength){
        super(title, cost, type);
        this.totalLength=totalLength;
    }
    @Override
    public String toString(){
        return super.toString()+"["+this.totalLength+"]";
    }
}
