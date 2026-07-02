package com.rudra.java8.prog1;



public class Cat implements Animal{
    public void eating(){
        System.out.println("Cat is eating");
    }
    public void running(){
        System.out.println("Cat  is running");

    }
    
    public void sleeping() {
        System.out.println("Cat is sleeping");
    }
    
    public void thinking(){
        Animal.super.thinking();
    }

    
}


   