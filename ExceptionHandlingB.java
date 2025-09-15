package exceptionhandlingb;

class MyException extends Exception{
    MyException(String message){
        super(message);
    }
}
class Example{
    void check(int val) throws MyException{
        if(val<0)
            throw new MyException("The value is negative");
    }
}
public class ExceptionHandlingB {
    public static void main(String[] args) {
        Example e=new Example();
        try{
            e.check(-3);
        }
        catch(MyException m)
        {
            m.printStackTrace();
        }
    }
    
}
