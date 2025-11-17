package com.hust.kstn.models;

import java.util.ArrayList;
import java.util.List;

public class CompactDisc extends Disc{
    private static int nbCompactDisc=0;
	private List <Director> directors=new ArrayList<>();
    private List <Singer> singers=new ArrayList<>();
    private List <Track> music=new ArrayList<>();
	private String iD;
    private double totalLength=0;
    public CompactDisc(String title, double cost, String type, List <Director> directors,List <Singer> singers,List <Track> music){
        double total=0;
        for (Track t:music){
            total=total+t.getLength();
        }
        super(title,cost,type, total);
        this.directors=directors;
        this.singers=singers;
        this.music=music;
        this.iD=String.format("CD%03d",nbCompactDisc);
		nbCompactDisc++;
    }
    @Override
    public String toString(){
        return "CD ["+this.iD+"]"+super.toString()+"\nDirector: "+this.directors.toString()
        +"\nSinger: "+this.singers.toString()+"\nTrack: "+this.music.toString();
    }
    public void showCD(){
        System.out.println(this.toString());
    }
}
