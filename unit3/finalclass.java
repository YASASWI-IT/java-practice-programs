final class A {
    int a;
    A(int X){
        a=X;
    }
    void display(){
        System.out.println("a="+a);
    }
}
class B extends A{
    int b;
    B(int X,int Y){
        super(X);
        this.b=Y;
    }
    void display(){
        System.out.println("b="+b);
    }
}
class finalclass{
    public static void main(String args[]){
        A objA = new A(10);
        B objB = new B(100,200);
        objA.display();
        objB.display();
    }
}