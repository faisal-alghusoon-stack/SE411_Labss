package edu.psu.se411.lab02;



import java.util.List;

import java.util.NoSuchElementException;



public class Part3Check {



    public static void main(String[] args) {



        Integer biggest = Stats.max(List.of(3, 9, 4));

        Check.that("max of integers", biggest == 9);



        Check.that("max of negative integers",

                Stats.max(List.of(-5, -2, -8)) == -2);



        String last = Stats.max(List.of("Riyadh", "Jeddah", "Tabuk", "Abha"));

        Check.that("max of strings", last.equals("Tabuk"));



        Student best = Stats.max(List.of(

                new Student("Sara", 87),

                new Student("Omar", 93),

                new Student("Lina", 78)));



        Check.that("max of students", best.getName().equals("Omar"));



        boolean thrown = false;



        try {

            Stats.max(List.<Integer>of());

        } catch (NoSuchElementException e) {

            thrown = true;

        }



        Check.that("max of an empty list throws NoSuchElementException", thrown);



        Check.summary();

    }

}
