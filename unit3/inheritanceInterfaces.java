public interface InterfaceA{
    void methodA();
}
public interface InterfaceB{
    void methodB();
}
public interface combinedinterface extends InterfaceA,InterfaceB{
    void methodC();
}
public class inheritanceInterfaces implemnts combinedinterface{
    public void methodA(){
        System.out.println("methodA implemented");
    }
    public void methodB(){
        System.out.println("methodB implemented");
    }
    public void methodC(){
        System.out.println("methodC implemented");
    }
}