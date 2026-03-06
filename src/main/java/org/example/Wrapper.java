package org.example;

public class Wrapper <T>{
    private T value;

    public Wrapper(T value) {
        this.value = value;
    }

    public boolean isEmpty() {
        return value == null;
    }

    public T get() {
        return value;
    }

    public void set(T value) {
        this.value = value;
    }
}
