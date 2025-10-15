interface MyInterface{
    void abstractMethod();
    default void defaultMethod(){
        System.out.println("default implementation");
    }
    static void staticMethod(){
        System.out.println("static implementation");
    }
}
class MyClass implements MyInterface{
    public void abstractMethod(){
        System.out.println("Abstract method implemented");
    }
    public void defaultMethod(){
        System.out.println("Overridden default method");
    }
}
public class defaultMethodsInterfaces{
    public static void main(String[] args){
        MyClass myclass = new MyClass();
        myclass.abstractMethod();
        myclass.defaultMethod();
        MyInterface.staticMethod();
    }
}