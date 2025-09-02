/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.firstdemo.swap;
import java.util.*;

public class Swap {
    public static void exchange(int a, int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println("After swap the value of a= " + a + " " + "the value of b= " + b);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        exchange(a,b);
        
    }
}