/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inheritance;

import java.util.Scanner;

class Person
{
    String name,dep;
    int age;
    Person()
    {
        name=new String();
        dep=new String();
        age=0;
    }
    void read()
    {
       Scanner in=new Scanner(System.in);
       System.out.println("Enter the name,age and department");
       name=in.next();
       age=in.nextInt();
       dep=in.next();
    }
    void print()
    {
        System.out.println("Name:"+name+"\nDepartment:"+dep+"\nAge:"+age);
    }
}
class Student extends Person
{
    int regno,m1,m2,m3,totalm,avgm;
    Student()
    {
        super();
        regno=m1=m2=m3=totalm=avgm=0;
    }
    void read()
    {
       Scanner in=new Scanner(System.in);
       super.read();
       System.out.println("Enter the register number and marks in subject 1,2 and 3");
       regno=in.nextInt();
       m1=in.nextInt();
       m2=in.nextInt();
       m3=in.nextInt();
    }
    void calculate()
    {
        totalm=m1+m2+m3;
        avgm=(m1+m2+m3)/3;
    }
    void print()
    {
        super.print();
        System.out.println("\nRegister number\tMark1\tMark2\tMark3\tToatl mark\tAverage mark\n"+regno+"\t\t"+m1+"\t"+m2+"\t"+m3+"\t"+totalm+"\t\t"+avgm);
    }
}
class Faculty extends Person
{
    int facid,bs,hra,da,tax,totalsal;
    Faculty()
    {
        super();
        facid=bs=hra=da=tax=totalsal=0;
    }
    void read()
    {
       Scanner in=new Scanner(System.in);
       super.read();
       System.out.println("Enter the faculty id,basic salary,HRA,DA and tax");
       facid=in.nextInt();
       bs=in.nextInt();
       hra=in.nextInt();
       da=in.nextInt();
       tax=in.nextInt();
    }
    void calculate()
    {
        totalsal=bs+hra+da-tax;
    }
    void print()
    {
        super.print();
        System.out.println("\nFaculty id\tBasic salary\tHRA\tDA\tTax\tToatl salary\n"+facid+"\t"+bs+"\t"+hra+"\t"+da+"\t"+tax+"\t"+totalsal);
    }
}
/**
 *
 * @author 2260455
 */
public class Inheritance {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int ch=0,n=10,i,id,t=0;
        Student s[]=new Student[10];
        Faculty f[]=new Faculty[10];
        Scanner in=new Scanner(System.in);
        while(ch<3){
            System.out.println("1.Store student details\n2.Store Faculty details\n3.Exit");
            ch=in.nextInt();
            switch(ch)
            {
                case 1:System.out.println("Enter number of students to be stored");
                       n=in.nextInt();
                       for(i=0;i<n;i++)  
                        {
                          s[i]=new Student();
                          s[i].read();
                          s[i].calculate();
                        }
                       break;
                case 2:System.out.println("Enter number of faculty to be stored");
                       n=in.nextInt();
                       for(i=0;i<n;i++)
                       {
                         f[i]=new Faculty();
                         f[i].read();
                         f[i].calculate();
                       }
                       break;
            }
        }
        ch=0;
        while(ch<3)
        {
           System.out.println("Enter 1.For student details\n2.For Faculty details\n3.Exit");
           ch=in.nextInt();
           switch(ch)
           {
            case 1:System.out.println("Enter Register number to search details");
                   id=in.nextInt();
                   for(i=0;i<n;i++)  
                   {
                       if(s[i].regno==id)
                       {
                           s[i].print();
                           t++;
                       }
                   }
                   if(t==0)
                   {
                       System.out.println("No match found!!");
                   }
                   break;
            case 2:System.out.println("Enter Faculty id to search details");
                   id=in.nextInt();
                   for(i=0;i<n;i++)  
                   {
                       if(f[i].facid==id)
                       {
                           f[i].print();
                           t++;
                       }
                   }
                   if(t==0)
                   {
                       System.out.println("No match found!!");
                   }
                   break;
           }
        }
    }
}
    
