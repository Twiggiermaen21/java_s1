/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad2dodatkowe1;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad2dodatkowe1 {

    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        int liczba ;
        double suma=0;
        double srednia=0;
        int pom=0;

        while( (liczba = in.nextInt()) !=150){
            suma = suma+liczba;
            srednia++;
        if(liczba%3==0);
        
        
        }
        System.out.println("suma: "+ suma);
         System.out.println("srednia: "+ (suma/srednia));
          System.out.println("liczby podzielne przez 3: "+pom);
        
        
    }
}
