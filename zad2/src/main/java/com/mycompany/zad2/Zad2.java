/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad2;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Scanner in2 = new Scanner(System.in);
        int a = in.nextInt();
        int b = in2.nextInt();
        int x = a;
        if (a < b) {
            for (int i = 0; i < b - a + 1; i++) {
                System.out.println(a + i);
            }
            System.out.println("-------------------------------------------------------");
            do {
                System.out.println(a);
                a++;
            } while (a <= b);

            System.out.println("-------------------------------------------------------");

            while (x <= b) {
                System.out.println(x);
                x++;
            }

        } else {
            System.out.println("Zle liczby");
        }

    }
}
