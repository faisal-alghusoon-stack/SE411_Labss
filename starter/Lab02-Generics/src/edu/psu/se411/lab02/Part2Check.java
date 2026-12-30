package edu.psu.se411.lab02;



public class Part2Check {



    public static void main(String[] args) {



        Pair<String, Integer> sara = Pair.of("Sara", 87);



        Check.that("getFirst", sara.getFirst().equals("Sara"));



        Check.that("getSecond", sara.getSecond() == 87);



        Pair<Integer, String> swapped = sara.swap();



        Check.that("swap exchanges the values",

                swapped.getFirst() == 87

                && swapped.getSecond().equals("Sara"));



        Pair<String, Character> letter = sara.withSecond('B');



        Check.that("withSecond keeps the first value",

                letter.getFirst().equals("Sara"));



        Check.that("withSecond replaces the second value",

                letter.getSecond() == 'B');



        Check.that("the original pair did not change",

                sara.getSecond() == 87);



        Check.summary();

    }

}
