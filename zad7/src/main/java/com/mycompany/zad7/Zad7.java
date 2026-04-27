/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad7;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad7 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Podaj pozycje lewego gornego rogu prostokata");
        int x = in.nextInt();
        int y = in.nextInt();
        System.out.println("Podajdlugosci bokow prostokata");
        int a = in.nextInt();
        int b = in.nextInt();
        for (int i = 1; i < y; i++) {
            System.out.println(">");
        }
        for (int g = 0; g < a; g++) {
            System.out.print(">");
            for (int j = 1; j < x; j++) {
                System.out.print("_");
            }
            for (int h = 0; h < b; h++) {
                System.out.print("x");

            }
            System.out.println();
        }

    }

}
