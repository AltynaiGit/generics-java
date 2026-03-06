package org.example;

public class Main {
        public static void main (String[]args){
            Pair<String, Integer> p = new Pair<>("возраст", 20);
            System.out.println(p.getFirst());
            System.out.println(p.getSecond());

            Pair<Integer, String> swapped = p.swap();
            System.out.println(swapped.getFirst());
            System.out.println(swapped.getSecond());
        }
    }
