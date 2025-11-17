package com.hust.kstn.garbage;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NoGarbage {
    public static void main(String[] args) {
        String filename="com/hust/kstn/garbage/test.txt";
        try {
            byte[]inputBytes={0};
            long startTime,endTime;
            inputBytes=Files.readAllBytes(Paths.get(filename));
            startTime=System.currentTimeMillis();
            StringBuilder outputString=new StringBuilder();
            for (byte b:inputBytes){
                outputString.append((char)b);
            }
            endTime=System.currentTimeMillis();
            System.out.println(endTime-startTime);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
//javac com/hust/kstn/garbage/NoGarbage.java
//java com.hust.kstn.garbage.NoGarbage