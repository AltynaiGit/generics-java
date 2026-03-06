package org.example;

public class Main {
    static void main() {
        Wrapper<String> w = new Wrapper<>("Привет");
        System.out.println(w.get());     // Привет
        System.out.println(w.isEmpty()); // false
        w.set(null);
        System.out.println(w.isEmpty()); // true
    }
}
