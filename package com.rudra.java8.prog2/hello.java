

public class hello implements A{
    public void test(){
        System.out.println(P);
        System.out.println(Q);

        m1();
        m2();

        m3();
        A.super.m3();

        m4();
        A.super.m4();

        A.m5();
        A.m6();
    }

    @Override 
    public void m1(){
        System.out.println("Hello in m1");
    }
    @Override 
    public void m2(){
        System.out.println("Hello in m2");
    }
    public static void m3(){
        System.out.println("Hello in m3");
    }
    public static void m5(){
        System.out.println("Hello in m5");
    }
}