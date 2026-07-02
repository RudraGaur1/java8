package com.rudra.java8.example1;

import java.util.function.Function;

public class Example1 {

    public static void main(String[] args){
        Function<String, Integer> func = Integer::parseInt;
        System.out.println(func.apply("50"));
    }
    
}
