public class Interface implements myInt{
    public void fun3(){
        System.out.println("Fun3");
    }
    public static void main(String[] args) {
        Interface i = new Interface();
        i.fun1();   //as it is default
        myInt.fun2();   //as it is static
        i.fun3();    // within the class 
    }
}

interface myInt{
    default void fun1(){
        System.out.println("Fun1");
    }
    static void fun2(){
        System.out.println("Fun2");
    }
    void fun3();
}
