/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkginterface;

import java.util.Scanner;

interface Bank
{
    void customerDetails();
    void getInterestRate();
}

class Axes implements Bank
{
    String customer_name,customer_id,bank;
    int years,balance,rateofinterest;
    float total;
    Axes()
    {
        customer_name=new String();
        customer_id=new String();
        bank="Axes";
        years=0;
        balance=0;
        total=0;
        rateofinterest=5;
    }
    @Override
    public void customerDetails()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Name and ID of the customer");
        customer_name=in.next();
        customer_id=in.next();
        System.out.println("Enter the Number of years and Balance of the customer");
        years=in.nextInt();
        balance=in.nextInt();
    }
    @Override
    public void getInterestRate()
    {
        total=(balance*years*rateofinterest/100)+balance;
        System.out.println("Customer name\tCustomer id\tNo of years\tBalance\t\tBank\tRate of interest\tTotal amount");
        System.out.println(customer_name+"\t\t"+customer_id+"\t\t"+years+"\t\t"+balance+"\t\t"+bank+"\t"+rateofinterest+"\t\t\t"+total);
    }
}
class ICIC implements Bank
{
    String customer_name,customer_id,bank;
    int years,balance,rateofinterest;
    float total;
    ICIC()
    {
        customer_name=new String();
        customer_id=new String();
        bank="ICIC";
        years=0;
        balance=0;
        total=0;
        rateofinterest=7;
    }
    @Override
    public void customerDetails()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Name and ID of the customer");
        customer_name=in.next();
        customer_id=in.next();
        System.out.println("Enter the Number of years and Balance of the customer");
        years=in.nextInt();
        balance=in.nextInt();
    }
    @Override
    public void getInterestRate()
    {
        total=(balance*years*rateofinterest/100)+balance;
        System.out.println("Customer name\tCustomer id\tNo of years\tBalance\t\tBank\tRate of interest\tTotal amount");
        System.out.println(customer_name+"\t\t"+customer_id+"\t\t"+years+"\t\t"+balance+"\t\t"+bank+"\t"+rateofinterest+"\t\t\t"+total);
    }
}
class SBI implements Bank
{
    String customer_name,customer_id,bank;
    int years,balance,rateofinterest;
    float total;
    SBI()
    {
        customer_name=new String();
        customer_id=new String();
        bank="SBI";
        years=0;
        balance=0;
        total=0;
        rateofinterest=8;
    }
    @Override
    public void customerDetails()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Name and ID of the customer");
        customer_name=in.next();
        customer_id=in.next();
        System.out.println("Enter the Number of years and Balance of the customer");
        years=in.nextInt();
        balance=in.nextInt();
    }
    @Override
    public void getInterestRate()
    {
        total=(balance*years*rateofinterest/100)+balance;
        System.out.println("Customer name\tCustomer id\tNo of years\tBalance\t\tBank\tRate of interest\tTotal amount");
        System.out.println(customer_name+"\t\t"+customer_id+"\t\t"+years+"\t\t"+balance+"\t\t"+bank+"\t"+rateofinterest+"\t\t\t"+total);
    }
}
public class Interface {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner in=new Scanner(System.in);
        int ch=0;
        while(ch!=4)
        {
            System.out.println("Enter\n1.Axes\n2.ICIC\n3.SBI\n4.Exit");
            ch=in.nextInt();
            switch(ch)
            {
                case 1:Axes a=new Axes();
                       a.customerDetails();
                       a.getInterestRate();
                       break;
                case 2:ICIC i=new ICIC();
                       i.customerDetails();
                       i.getInterestRate();
                       break;
                case 3:SBI s=new SBI();
                       s.customerDetails();
                       s.getInterestRate();
                       break;
                case 4:System.out.println("Exit");
                       break;
                default:System.out.println("Enter valid choice");
            }
        }
    }
    
}
