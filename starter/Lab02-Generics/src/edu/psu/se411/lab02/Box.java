package edu.psu.se411.lab02;



/** Holds one item of any type, written the way Java code looked before generics. */



public class Box<T> {

    private T item;



    public Box(T item) {

        this.item = item;

    }



    public T get() {

        return item;

    }

}




