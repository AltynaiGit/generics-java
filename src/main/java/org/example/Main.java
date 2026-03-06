package org.example;

public class Main {
    public static <T extends Comparable<T>> T max(T a, T b) {
        if (a.compareTo(b) > 0) {
            return a;
        } else {
            return b;
        }
    }
    static void main() {
        System.out.println(max(3, 7));
        System.out.println(max("яблоко", "банан"));
        System.out.println(max(3.14, 2.71));
    }
}
