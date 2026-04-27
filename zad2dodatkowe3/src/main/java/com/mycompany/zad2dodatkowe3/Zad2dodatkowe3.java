/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad2dodatkowe3;

import java.util.Scanner;



/**
 *
 * @author Kacper
 */
public class Zad2dodatkowe3 {

    public static void main(String[] args) {
     Scanner in = new Scanner (System.in);
     int liczba;
     double suma=0;
     double pom=0;
     int dodatnia=0;
     while((liczba= in.nextInt())!=150){
         suma=suma+liczba;
         pom++;
         if(liczba>0){
             dodatnia++;
         }
     }
     
        System.out.println("srednia art: "+suma/pom);
        System.out.println("liczby dodatnie: "+dodatnia );
        
        
    }
}
