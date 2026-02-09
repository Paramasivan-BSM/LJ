package org.example;


import org.example.oop.Father;
import org.example.oop.Son;

public class Main  {


    public static void main(String[] args) {


//        Student[] IT = new Student[2];
//
//
//
//
//
//        IT[0] = new Student("Glen",0,true);
//        IT[1] = new Student("Max",1,false);
//
//
//
//        Scanner scr = new Scanner(System.in);
//
//        System.out.println("Student Id");
//
//        int id = scr.nextInt();
//
//
//         Student data =  IT[id];
//        data.setResult(true);
//
//
//         if (data.isResult()){
//
//             System.out.println("Name:" + data.name);
//             System.out.println("ID:" + data.id);
//             System.out.println("Result:" + "Pass" );
//
//         }
//         else{
//             System.out.println("Name:" + data.name);
//             System.out.println("ID:" + data.id);
//             System.out.println("Result:" + "Fail");
//         }



        Father f = new Father();


        Vehicle v1 = new Vehicle("Tesls",2020);


        Car BMW = new Car("BMW",2020);

        System.out.println(BMW.name);

        BMW.info();











































































































    }


}
