package edu.psu.se411.lab02;

/** Turns an input of type T into an output of type R. */
public interface Transformer<T, R> {
    R transform(T input);
}
