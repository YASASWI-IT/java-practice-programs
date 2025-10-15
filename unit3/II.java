interface InterfaceA{
    void methodA();
}
interface InterfaceB{
    void methodB();
}
interface combinedinterface extends InterfaceA,InterfaceB{
    void methodC();
}
class inheritanceInterfaces implements combinedinterface{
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
public class II{
    public static void main(String[] args){
        inheritanceInterfaces IIS = new inheritanceInterfaces();
        IIS.methodA();
        IIS.methodB();
        IIS.methodC();

    }
}
