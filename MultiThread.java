/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package multithread;

import java.util.Scanner;

class A extends Thread{
    @Override
    public void run() {
        System.out.println("Fibonacci Series");
        Scanner in=new Scanner(System.in);
        int x,y,z,i,num;
        System.out.println("Enter the number");
        num=in.nextInt();
        x=0;
        y=1;
        z=1;
        System.out.println(x);
        System.out.println(y);
        for(i=1;i<=num-2;i++){
            System.out.println(z);
            x=y;
            y=z;
            z=x+y;
        }
    }
}
class B implements Runnable{
    @Override
    public void run() {
        System.out.println("Multiplication table");
        Scanner in=new Scanner(System.in);
        int num;
        System.out.println("Enter the number");
        num=in.nextInt();
        for(int i=0;i<=10;i++)
        {
           System.out.println(num+"*"+i+"="+(num*i));
        }
    }
}
public class MultiThread {
    public static void main(String[] args){
        A a=new A();
        a.run();
        B b=new B();
        Thread t=new Thread(b);
        t.start();
    }
}

   


    
    

