
package exceptionhandlinga;

class Example{
    int a=20;
    int b=0;
    int c;
    void Divison()
    {
        try{
            c=a/b;
            System.out.println(c);
        }
        catch(Exception e){
            System.out.println("Division by 0 is not possible");
        }
        finally{
            System.out.println("Program executed");
        }
    }
}
public class ExceptionHandlingA {

    public static void main(String[] args) {
        Example e=new Example();
        e.Divison();
    }
    
}
