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
public class noavg4 {
    public static void main(String[] args) {
    Scanner Sc = new Scanner(System.in);
        System.out.println("Enter the 3 numbers");
        int a= Sc.nextInt();
        int b= Sc.nextInt();
        int c= Sc.nextInt();
        int avg= (a+b+c)/3;
        System.out.println("The average of the 3 numbers is " +avg);
}
}
