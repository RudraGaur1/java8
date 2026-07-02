public class jtc1{
    public static void main(String[] args){
        B h1=()->{System.out.println("Hello jtc1");};


        h1.display();
        h1.m1();
        B.m2();

        B h2=()-> {System.out.println("HEllo jtc3");};
        h2.m1();
        B.m2();
        h2.display();
    }
}