# Lab 02 - Answers

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

1. Prediction

The program fails at the line where a String is retrieved and treated as an Integer. With the original Box class, the error happens at runtime because Object requires a cast.

2. After using generics

After changing Box into Box<T>, Java detects the incorrect type during compilation. This prevents the program from running with an invalid type.

**Part 3.1. Why did the compiler refuse the first method?

The compiler does not know that T has a compareTo method. The type parameter must extend Comparable so that Java knows the objects can be compared.

2. Why use extends Comparable?

It restricts T to types that can be compared. This allows the max method to use compareTo safely.
**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`?

. Prediction

A List<Integer> cannot be passed to a method expecting List<Number>, even though Integer extends Number.

2. What could go wrong?

If Java allowed this, the method could add a Double such as 3.14 to a List<Integer>. This would break type safety.

3. Why use List<? extends Number>?

The wildcard allows the method to accept lists of different Number subclasses, such as Integer and Double. However, we cannot safely add new numbers to the list.

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means:

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough?

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`?

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost?
