interface MyInterface{
    static void staticMethod(){
        System.out.println("static method in interface");
    }
    void abstaractMethod();
}
class MyClass implements MyInterface{
    public void abstractMethod(){
        System.out.println("Abstract method implemented");
    }
}
public class staticMethodInterface{
    public static void main(String[] args){
        MyInterface.staticMethod();
    }
}