package com.hust.kstn.parameters;
public class TestingParameters {
    public static void main(String []arg){
        Student s1=new Student(1,"A");
        Student s2=new Student(2,"B");
        swap(s1,s2);
        System.out.println ("First student:"+s1.getName());
        System.out.println ("Second student:"+s2.getName());
    }
    public static void swap (Student o1, Student o2){
        String tmp= o1.getName();
        int id=o1.getStudentId();
        o1.setName(o2.getName());
        o1.setStudentId(o2.getStudentId());
        o2.setName(tmp);
        o2.setStudentId(id);
    }
}
