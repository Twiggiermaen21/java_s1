/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad3;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad3 {

    public static void main(String[] args) {
 Scanner in = new Scanner (System.in);
 System.out.println("Podaj liczbe calkowita dodatnia:");
 int liczba= in.nextInt();
 int i =0;
 System.out.println("potegi 2 :");
 do{

    System.out.println(Math.pow(2,i));
    
     i++;
}   while(Math.pow(2,i)<liczba);  

    
    
    
    
    
    }
}
