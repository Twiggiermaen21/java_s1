/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad11;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad11 {

    public static void main(String[] args) {
       Scanner in= new Scanner ( System.in);
       int wysokosc = in.nextInt();
       int m=1;
       int n=wysokosc;
       for(int i=0;i<wysokosc;i++){
           for(int j=0;j<n;j++){
               System.out.print(" ");
           }
            for(int j=0;j<m;j++){
            System.out.print("*");
            }
            System.out.println();
       n--;
       m=m+2;
       }    
    
       }
    }

