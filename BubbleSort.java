/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bubblesort;

import java.util.Scanner;

/**
 *
 * @author 2260455
 */
public class BubbleSort {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int arr[]=new int[50];
        Scanner in =new Scanner(System.in);
        int num,i,j,temp;
        System.out.println("Enter the number of values to be stored in the array");
        num=in.nextInt();
        for(i=0;i<num;i++)
        {
            System.out.println("Enter the "+(i+1)+" number of the array");
            arr[i]=in.nextInt();
        }
        System.out.println("The elements of the array in sorted order are");
        for(i=0;i<num;i++)
        {
            for(j=i+1;j<num;j++)
            {
                if(arr[j]<arr[i])
                {
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(i=0;i<num;i++)
        {
            System.out.println(arr[i]);
        }
    }
    
}
