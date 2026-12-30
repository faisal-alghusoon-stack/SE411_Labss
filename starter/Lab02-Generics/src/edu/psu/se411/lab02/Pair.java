package edu.psu.se411.lab02;





public class Pair<A, B> {

    private final A first;

    private final B second;



    public Pair(A first, B second) {

        this.first = first;

        this.second = second;

    }



    public A getFirst() {

        return first;

    }



    public B getSecond() {

        return second;

    }



    public Pair<B, A> swap() {

        return new Pair<>(second, first);

    }



    public static <A, B> Pair<A, B> of(A first, B second) {

        return new Pair<>(first, second);

    }



    public <C> Pair<A, C> withSecond(C second) {

        return new Pair<>(first, second);

    }

}
