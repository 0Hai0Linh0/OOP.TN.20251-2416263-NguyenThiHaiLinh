package com.hust.kstn.test;
import java.util.ArrayList;
import java.util.List;

import com.hust.kstn.models.CompactDisc;
import com.hust.kstn.models.Director;
import com.hust.kstn.models.Singer;
import com.hust.kstn.models.Track;

public class CompactDiscTest {
    public static void main (String []arg){
        Director d1 = new Director("Christopher Nolan", 1970, "British-American film director");
        Director d2 = new Director("Quentin Tarantino", 1963, "American film director");
        List<Director>directors=new ArrayList<>();
        directors.add(d1);directors.add(d2);
        
        Singer s1 = new Singer("Ariana Grande", 1993, "American singer and songwriter");
        Singer s2 = new Singer("Ed Sheeran", 1991, "British singer and songwriter");
        List<Singer>singers=new ArrayList<>();
        singers.add(s1);singers.add(s2);

        Track t1 = new Track("Intro", 1.25);
        Track t2 = new Track("Main Theme", 3.80);
        Track t3 = new Track("Finale", 2.40);
        List<Track> music = new ArrayList<>();
        music.add(t1);music.add(t2);music.add(t3);

        CompactDisc cd = new CompactDisc("Greatest Hits", 19.99, "Music Album", directors, singers, music);
        cd.showCD();
    }
}
/* cd "/Users/linhnguyen/Documents/GitHub/OOP.TN.20251-202416263_NguyenThiHaiLinh/AimsProject"

linhnguyen@192 AimsProject % javac -cp src src/com/hust/kstn/models/*.java src/com/hust/kstn/test/CompactDiscTest.java

linhnguyen@192 AimsProject % java -cp src com.hust.kstn.test.CompactDiscTest */