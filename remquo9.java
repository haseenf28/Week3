/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.addnos1;

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class remquo9 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter Divisor and Dividend respectively");
        double a= Sc.nextDouble();
        double b= Sc.nextDouble();
        
        double q = b/a;
        double r = b%a;
        System.out.println("The Quotient is " +q);
        System.out.println("The Remainder is " +r);
    }
}
