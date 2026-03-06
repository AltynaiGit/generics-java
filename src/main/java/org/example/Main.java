package org.example;

public class Main {
    public static <T > void swap (T[]array,int i, int j){
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    static void main() {
        Integer[] nums = {1, 2, 3, 4, 5};
        swap(nums, 0, 4);
        for (Integer n : nums){
            System.out.println(n + " ");
        }
        System.out.println();

        String[] words = {"яблоко", "банан", "вишня"};
        swap(words, 0, 2);
        for (String w  : words){
            System.out.println(w + " ");
        }
    }
}
