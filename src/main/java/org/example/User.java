package org.example;

public class User {


    String name;
    int id;
    private double balance;



    User(String n, int i, Double d){


        this.name = n;
        this.id = i;
        this.balance = d;


    }



    void withdraw(double amount){

        if (amount <= 0 || amount > balance){

            System.out.println("Invalid Amount");


        }
        else {

            balance -= amount;
        }



    }

    void deposit(double v){

        this.balance += 1000;


    }








}
