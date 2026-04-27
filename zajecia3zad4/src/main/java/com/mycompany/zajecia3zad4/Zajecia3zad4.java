/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia3zad4;

import static java.lang.Math.abs;
import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia3zad4 {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int liczba = in.nextInt();
        int[] tab = new int[32];
        int j = 0;
        int x=0;
        if (liczba > 0) {
            System.out.print("0.");
        } else {
            System.out.print("1.");
        }
        liczba = abs(liczba);
        while (liczba != 0) {
            
            tab[j] = liczba % 2;
            liczba = liczba / 2;
            j++;
            x++;
        }
        for (int i =x-1; i >=0; i--) {
            System.out.print(tab[i]);
            
        }
        
    }
}
