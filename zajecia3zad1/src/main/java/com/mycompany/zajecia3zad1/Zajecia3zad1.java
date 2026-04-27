/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia3zad1;

import java.util.Random;

/**
 *
 * @author Kacper
 */
public class Zajecia3zad1 {

    public static void main(String[] args) {
        Random r = new Random();
        int[] tab = new int[10];
        int max = tab[0];
        int min = tab[0];
        double srednia = 0;
        int msr = 0;
        int wsr = 0;

        for (int i = 0; i < 10; i++) {
            tab[i] = r.nextInt(21) - 10;
        }
        for (int i = 0; i < 10; i++) {
            System.out.print(tab[i] + "   ");
        }
        System.out.println();
        for (int i = 0; i < 10; i++) {
            if (tab[i] > max) {
                max = tab[i];
            }
            if (tab[i] < min) {
                min = tab[i];
            }

        }
        System.out.println("najwieksza wartosc: " + max);
        System.out.println("najmiejsza wartosc: " + min);
        for (int i = 0; i < 10; i++) {
            srednia = srednia + tab[i];
        }
        srednia = srednia / 10;
        System.out.println("srednia: " + srednia);
        for (int i = 0; i < 10; i++) {
            if (tab[i] > srednia) {
                wsr++;
            } else if (tab[i] < srednia) {
                msr++;
            }
        }
        System.out.println("mniejsze od sredniej: " + msr);
        System.out.println("wieksze od sredniej: " + wsr);
        for (int i = 9; i >= 0; i--) {
            System.out.print(tab[i] + "   ");
        }
    }
}
