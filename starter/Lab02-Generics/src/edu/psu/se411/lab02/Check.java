package edu.psu.se411.lab02;

/** Small helper used by the check programs. Do not modify. */
public final class Check {

    private static int passed = 0;
    private static int failed = 0;

    private Check() {
    }

    public static void that(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + description);
        } else {
            failed++;
            System.out.println("FAIL  " + description);
        }
    }

    public static void summary() {
        System.out.println("---- " + passed + " passed, " + failed + " failed");
    }
}
