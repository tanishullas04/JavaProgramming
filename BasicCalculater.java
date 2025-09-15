/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package basic.calculater;

import java.util.Scanner;

/**
 *
 * @author 2260455
 */
public class BasicCalculater {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner in=new Scanner(System.in);
        int num1,num2;
        int ch=0;
        while(ch!=5){
            System.out.println("Enter\n1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Exit");
            ch=in.nextInt();
            switch(ch)
            {
                case 1: System.out.println("Enter the two numbers to be added");
                        num1=in.nextInt();
                        num2=in.nextInt();
                        System.out.println((num1+num2)+" is the sum of "+num1+" and "+num2);
                        break;
                case 2: System.out.println("Enter the two numbers to be subtracted");
                        num1=in.nextInt();
                        num2=in.nextInt();
                        System.out.println((num1-num2)+" is the difference of "+num1+" and "+num2);
                        break;
                case 3: System.out.println("Enter the two numbers to be multiplied");
                        num1=in.nextInt();
                        num2=in.nextInt();
                        System.out.println((num1*num2)+" is the product of "+num1+" and "+num2);
                        break;
                case 4: System.out.println("Enter the two numbers to be divided");
                        num1=in.nextInt();
                        num2=in.nextInt();
                        System.out.println((num1/num2)+" is the qutiont of "+num1+" and "+num2);
                        break;
                case 5:System.out.println("Exit");
                        break;
                default:System.out.println("Enter valid choice");
            }
        }
    }
}
