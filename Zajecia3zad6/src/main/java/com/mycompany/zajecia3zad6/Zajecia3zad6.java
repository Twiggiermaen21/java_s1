/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia3zad6;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia3zad6 {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = 0; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        int pom = 0;
        boolean[][] tab = new boolean[n][n];
        for (int a = 0; a < n; a++) {
            for (int b = 0; b < n; b++) {
                for (int x = 2; x <= n; x++) {
                    
                    if ((a + 1) % x == 0 && (b + 1) % x == 0) {
                        pom++;
                    }
                    
                }
                tab[a][b] = pom == 0;
                pom = 0;
            }
            
        }
        for (int i = 0; i < n; i++) {
            System.out.print(i + 1 + " ");
            for (int j = 0; j < n; j++) {
                
                if (tab[i][j] == true) {
                    System.out.print("+" + " ");
                    
                } else {
                    System.out.print("." + " ");
                }
            }
            System.out.println();
        }
        
    }
}
