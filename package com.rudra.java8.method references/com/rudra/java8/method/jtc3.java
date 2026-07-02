package com.rudra.java8.method;


public class jtc3{
    public static void main(String[] args){
        Hello hello1=(a,b)->{
            int sum =a+b;
            System.out.println("Sum :"+sum);
            return sum;
        };
        int sum1=hello1.test(100,80);
        System.out.println("Sum: "+ sum1);

        Hello h2=MyInteger::findSum;
        int sum2=h2.test(9,9);
        System.out.println("sum is:"+sum2);

        MyInteger myinti=new MyInteger();
        Hello hu=myinti::findmul;
        int don = hu.test(99,9);
        System.out.println(  "Result is: " + don);


        Hello hello3 = Integer::sum;
        int sum3 = hello3.test(100, 50);
        System.out.println("Sum : " + sum3);
        Hello hello4 = Integer::max;
        int max = hello4.test(100, 50);
        System.out.println("Max : " + max);
        Hello hello5 = Integer::min;
        int min = hello5.test(100, 50);
        System.out.println("Min : " + min);
        System.out.println("Done!!!");
    } 
}