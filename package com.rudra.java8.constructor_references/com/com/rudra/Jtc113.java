package com.rudra;

class Jtc113{
    public static void main(String[] args){
        //This is normal way to call through lambda Expression
        Hello h1=(a,b,c,d)->{
            Course c1=new Course(a,b,c,d);
            return c1;
        };
        Course c11= h1.test(101,"Java", "1 Year", "SOm");
        System.out.println(c11);

        //This is calling constructor reference through lambda expression

        Hello h2=Course::new;
        Course c2=h2.test(102,"SpringBoot","6 months","Som Rai");

        System.out.println(c2);

    }
}