package edu.psu.se411.lab02;

import java.util.ArrayList;
import java.util.List;

public class HomeCheck {

    public static void main(String[] args) {
        stage1();
        stage2();
        stage3();
        stretch();
        Check.summary();
    }

    private static void stage1() {
        /* Stage 1: remove this line and the matching end-of-comment line.

        Pipeline<String, String> empty = Pipeline.start();
        Check.that("an empty pipeline returns its input", empty.execute("hello").equals("hello"));

        Pipeline<String, String> clean = empty.then(s -> s.trim()).then(s -> s.toUpperCase());
        Check.that("steps that keep the type", clean.execute("  sara ").equals("SARA"));

        Pipeline<String, Integer> length = clean.then(s -> s.length());
        Pipeline<String, Boolean> isShort = length.then(n -> n < 5);
        Check.that("steps that change the type", length.execute("  sara ") == 4);
        Check.that("steps that change the type twice", isShort.execute("  sara "));

        Pipeline<Integer, Integer> numbers = Pipeline.start();
        Check.that("steps run in order (add, then double)",
                numbers.then(n -> n + 1).then(n -> n * 2).execute(5) == 12);

        */
    }

    private static void stage2() {
        /* Stage 2: remove this line and the matching end-of-comment line.

        Pipeline<Integer, Integer> start = Pipeline.start();
        Pipeline<Integer, Integer> base = start.then(n -> n + 1);
        Pipeline<Integer, Integer> doubled = base.then(n -> n * 2);
        Pipeline<Integer, String> text = base.then(n -> "#" + n);
        Check.that("first branch", doubled.execute(5) == 12);
        Check.that("second branch", text.execute(5).equals("#6"));
        Check.that("the base pipeline did not change", base.execute(5) == 6);

        List<String> log = new ArrayList<>();
        Pipeline<Integer, Integer> logged = start.then(n -> {
            log.add("ran");
            return n;
        });
        Check.that("then does not run the step", log.isEmpty());
        logged.execute(1);
        logged.execute(2);
        Check.that("execute runs the step every time", log.size() == 2);

        Pipeline<Number, Number> numbers = Pipeline.start();
        Pipeline<Number, String> rounded = numbers.then(n -> "" + Math.round(n.doubleValue()));
        List<Integer> integers = List.of(1, 2);
        List<Double> doubles = List.of(1.2, 2.7);
        Check.that("executeAll accepts a List<Integer>", rounded.executeAll(integers).equals(List.of("1", "2")));
        Check.that("executeAll accepts a List<Double>", rounded.executeAll(doubles).equals(List.of("1", "3")));

        */
    }

    private static void stage3() {
        /* Stage 3: remove this line and the matching end-of-comment line.

        Pipeline<String, String> report = GradeReport.build();
        Check.that("one line", report.execute("  sara , 87 ").equals("SARA: B"));
        Check.that("several lines", report.executeAll(List.of("omar,90", " Lina,79", "ali , 60", "noor,59 "))
                .equals(List.of("OMAR: A", "LINA: C", "ALI: D", "NOOR: F")));

        */
    }

    private static void stretch() {
        /* Stretch goal: remove this line and the matching end-of-comment line.

        Transformer<Object, String> describe = o -> "<" + o + ">";
        Pipeline<Integer, Integer> integers = Pipeline.start();
        Pipeline<Integer, String> described = integers.then(describe);
        Check.that("a Transformer<Object, String> works after an Integer step", described.execute(7).equals("<7>"));

        */
    }
}
