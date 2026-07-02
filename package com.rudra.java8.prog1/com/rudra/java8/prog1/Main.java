package com.rudra.java8.prog1;



class Main {
    public static void main(String[] args) {
        System.out.println("This is the main method");

        Cat c1 = new Cat();
        c1.sleeping();
        c1.running();
        c1.thinking();
        c1.eating();
        
        Dog d1 =null;
        d1=new Dog();
        d1.eating();
        d1.running();
        d1.sleeping();
    }
}

