package edu.psu.se411.lab02;



public class Part1 {

    public static void main(String[] args) {

        Box<String> name = new Box<>("Sara");

        Box<Integer> grade = new Box<>(87);



        String first = name.get();

        System.out.println("Name: " + first);



        Integer second = grade.get();

        System.out.println("Grade: " + second);

    }

}