package innerclass;

class Outer
{
    void msg()
    {
            System.out.println("This is the outer class\n");
    }
    class Inner
    {
        void msg()
        {
            System.out.println("This is the inner class\n");
        }
    }
}
abstract class Anonymous
{
    abstract void print();
}
public class InnerClass {

    public static void main(String[] args) {
        Anonymous a=new Anonymous()
        {
            @Override
            void print()
            {
                System.out.println("This is the anonymous inner class\n");
            }  
        };
        a.print();
        Outer o=new Outer();
        Outer.Inner i=o.new Inner();
        o.msg();
        i.msg();
    }    
}
