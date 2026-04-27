/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad5;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad5 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pom = 0;
        int liczba = 0;
        int max = 0;
        int min = Integer.MAX_VALUE;
        double suma = 0;
        double srednia = 0;
        while ((liczba = in.nextInt()) != 0) {
            if (liczba > max) {
                max = liczba;
            }
            if (liczba < min && liczba != 0) {
                min = liczba;
            }
            suma = suma + liczba;
            pom++;
        }
        srednia = suma / pom;
        System.out.println("min: " + min);
        System.out.println("max: " + max);
        System.out.println("suma: " + suma);
        System.out.println("srednia: " + srednia);
    }
}
