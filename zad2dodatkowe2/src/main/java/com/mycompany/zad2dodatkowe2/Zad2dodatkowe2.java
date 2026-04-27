/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad2dodatkowe2;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad2dodatkowe2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random r = new Random();
        int liczba;
        int max = 0;
        double k = 0;
        double x = 0;
        double y = 0;

        double pom2 = 0;
        while ((liczba = in.nextInt()) > 1) {
            if (liczba > max) {
                max = liczba;
            }
        }
        for (int i = 1; i <= max; i++) {
            int a = r.nextInt(400) - 199;
            System.out.println(a);

            if (i % 2 == 0 && a > 0) {
                x = x + a;
                k++;
            }
            if (i % 3 == 0) {
                y = y + a;
                pom2++;
            }
        }
        System.out.println(k);
        System.out.println("srednia co drugich liczb: " + (x / k));
        System.out.println("srednia co trzecich liczb: " + (y / pom2));

    }
}
