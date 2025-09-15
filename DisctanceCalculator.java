/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package disctancecalculator;

import java.util.Scanner;

/**
 *
 * @author 2260455
 */
class Distance
{
    int feet;
    int inches;
    Distance()
    {
        feet=0;
        inches=0;
    }
    Distance(int x,int y)
    {
        feet=x;
        inches=y;
    }
    void setDistance()
    {
        System.out.println("Enter the distance in feet and inches");
        Scanner in=new Scanner(System.in);
        feet=in.nextInt();
        inches=in.nextInt();
    }
    void addDistance(Distance x,Distance y)
    {
        int f=0;
        int i=0;
        if((x.inches+y.inches)<12)
        {
            i=x.inches+y.inches;
        }
        else
        {
            i=x.inches+y.inches-12;
            f++;
        }
        f=x.feet+y.feet;
        System.out.println("The total distance is "+f+" feet and "+i+" inches");
    }
    void printDistance()
    {
        System.out.println("The distance is "+feet+" feet and "+inches+" inches");
    }       
}
public class DisctanceCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Distance d1=new Distance();
        Distance d2=new Distance(5,6);
        d1.setDistance();
        d1.printDistance();
        d2.printDistance();
        d1.addDistance(d1, d2);
        
    }
    
}
