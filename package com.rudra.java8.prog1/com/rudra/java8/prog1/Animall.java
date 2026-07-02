package com.rudra.java8.prog1;


public interface Animall{
    public abstract void eating();
    public abstract void sleeping();
    default void running(){
        System.out.println("Animall is running");
    }

    default void thinking(){
        System.out.println("Animall is thinking");
    }
}

