package org.example.oop;

public class Student {

    String name;
    int id;

    public void setResult(boolean result) {
        this.result = result;
    }

    private boolean result;

    public Student(String name, int id, boolean result) {
        this.name = name;
        this.id = id;
        this.result = result;
    }

    public boolean isResult() {
        return result;
    }





}
