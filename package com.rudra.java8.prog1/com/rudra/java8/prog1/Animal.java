package com.rudra.java8.prog1;


public interface Animal{
    public abstract void eating();
    public abstract void sleeping();
    default void running(){
        System.out.println("Animal is running");
    }

    default void thinking(){
        System.out.println("Animal is thinking");
    }
}

