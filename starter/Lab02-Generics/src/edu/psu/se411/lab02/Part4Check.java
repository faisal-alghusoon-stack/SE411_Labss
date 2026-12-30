package edu.psu.se411.lab02;



import java.util.List;



public class Part4Check {



    public static void main(String[] args) {



        List<Number> mixed = List.of(1, 2.5);

        Check.that("sum of a List<Number>",

                Stats.sum(mixed) == 3.5);



        List<Integer> grades = List.of(87, 93, 78);

        Check.that("sum of a List<Integer>",

                Stats.sum(grades) == 258.0);



        List<Double> prices = List.of(1.5, 2.5);

        Check.that("sum of a List<Double>",

                Stats.sum(prices) == 4.0);



        Check.summary();

    }

}