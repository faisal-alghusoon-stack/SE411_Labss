package edu.psu.se411.lab02;



import java.util.List;

import java.util.NoSuchElementException;



public class Stats {



    public static <T extends Comparable<? super T>> T max(List<T> items) {

        if (items.isEmpty()) {

            throw new NoSuchElementException("List is empty");

        }



        T largest = items.get(0);



        for (int i = 1; i < items.size(); i++) {

            T current = items.get(i);



            if (current.compareTo(largest) > 0) {

                largest = current;

            }

        }



        return largest;

    }



    public static double sum(List<? extends Number> numbers) {

        double total = 0.0;



        for (Number number : numbers) {

            total += number.doubleValue();

        }



        return total;

    }

}