@FunctionalInterface
public interface B {
    void display();

    default void m1(){
        System.out.println("Hello m1()");
        //display();
    }    

    static void m2(){
        System.out.println("Hello m2()");
    }
}
