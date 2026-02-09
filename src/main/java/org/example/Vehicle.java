package org.example;

public class Vehicle {

    String name;
    int yearofManufacturing;

    public Vehicle(String name, int yearofManufacturing) {
        this.name = name;
        this.yearofManufacturing = yearofManufacturing;
    }

    void getInfo(){

        System.out.println("Name:" + this.name);
        System.out.println("MNY : "+ this.yearofManufacturing);
    }



}
