package com.hust.kstn.models;

import java.util.ArrayList;
import java.util.List;

public class CompactDisc {
    private static int nbCompactDisc=0;
    private String title;
	private String type;
	private List <Director> directors=new ArrayList<>();
    private List <Singer> singers=new ArrayList<>();
    private List <Track> music=new ArrayList<>();
	private String iD;
	private double cost;
    private double totalLength=0;
    public CompactDisc(String title, double cost, String type, List <Director> directors,List <Singer> singers,List <Track> music){
        this.title=title;
        this.cost=cost;
        this.type=type;
        this.directors=directors;
        this.singers=singers;
        this.music=music;
        this.iD=String.format("CD%03d",nbCompactDisc);
		nbCompactDisc++;
    }
    private double calculateLength(){
        for (Track t:music){
            totalLength=totalLength+t.getterLength();
        }
        return totalLength;
    }
    @Override
    public String toString(){
        return "CD ["+this.iD+"]"+"["+this.title+"]"+"["+this.cost+"]"+"["+this.type+"]"+"["+this.calculateLength()+"]"+"\nDirector: "+this.directors.toString()
        +"\nSinger: "+this.singers.toString()+"\nTrack: "+this.music.toString();
    }
    public void showCD(){
        System.out.println(this.toString());
    }
}
