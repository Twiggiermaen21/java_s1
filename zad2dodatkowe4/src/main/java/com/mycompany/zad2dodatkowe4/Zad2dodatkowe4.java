/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad2dodatkowe4;

import java.util.Random;

/**
 *
 * @author Kacper
 */
public class Zad2dodatkowe4 {

    public static void main(String[] args) {
        Random r = new Random();
        int a;
        int pom = 0;
        double suma = 0;
        double iloczyn=1;
        while ((a = r.nextInt(301) - 150) != 0) {
            pom++;
            if (a % 2 == 0) {
                suma = suma + a;
            }
        }
        for(int i=0;i<pom;i++){
a=r.nextInt(21)-10;
       if(a%2 !=0 && a<0){
           iloczyn=iloczyn*a;
       }
        
        }
        System.out.println("suma: " +suma);
        System.out.println("iloczyn: " +iloczyn);
        System.out.println("stosunek suma do iloczyn: " + (suma/iloczyn));
    }
}
