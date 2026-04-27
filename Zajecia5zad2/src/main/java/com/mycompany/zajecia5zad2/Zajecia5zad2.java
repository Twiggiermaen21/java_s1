/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia5zad2;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(ciag_fibonacciego(n));

        int wynik2 = 0;
        int pom0 = 0;
        int pom1 = 1;
        

        for (int i = n - 2; i > 0; i--) {
           
                wynik2 = pom0 + pom1;
System.out.println(wynik2);
                pom1 = wynik2;
                pom0 = pom1;

              

        }
       

    }

    public static int ciag_fibonacciego(int n) {
        if (n == 0) {
            return 0;

        } else if (n == 1) {
            return 1;

        } else {
            return ciag_fibonacciego(n - 1) + ciag_fibonacciego(n - 2);
        }

    }

}
