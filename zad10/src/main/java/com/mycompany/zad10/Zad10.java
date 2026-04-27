/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad10;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad10 {

    public static void main(String[] args) {
       Scanner in= new Scanner(System.in);
       int liczba =in.nextInt();
       int pom=0;
       double sredniaparzysta = 0;
       double pomparzysta =0;
       double srednianieparzysta =0;
       double pomnieparzysta =0;
       int suma=0;
       do{
         pom=  liczba%10;
                   liczba=liczba/10;
                   suma=suma+pom;
                   if(pom%2==0){
                       sredniaparzysta = sredniaparzysta +pom;
                        pomparzysta++;
                   }else{ srednianieparzysta = srednianieparzysta + pom;
                    pomnieparzysta++ ;
                   }
       }while(liczba!=0);
       System.out.println("suma cyfr: " + suma);
    System.out.println("srednianieparzysta: " + srednianieparzysta/pomnieparzysta);
    System.out.println(" sredniaparzysta: " + sredniaparzysta/pomparzysta);
    }
}
