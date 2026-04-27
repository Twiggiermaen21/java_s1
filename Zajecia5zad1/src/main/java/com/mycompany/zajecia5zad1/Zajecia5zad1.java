/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia5zad1;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int pom = 1;
        int wynik = silnia1(n, pom);
        int wynik2=silnia2(n);
        System.out.println(wynik);
System.out.println(wynik2);
    }

    public static int silnia1(int n, int pom) {
        for (int i = 1; i <= n; i++) {

            pom = pom * i;
        }

        return pom;
    }
    
    
public static int silnia2 (int n){
    if(n>0){
        return n*silnia2(n-1);
        
    }
    return 1;
}

}
