/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad6;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random r = new Random();
        int liczba = 0;
        int a = r.nextInt(102) + 1;
        System.out.println(a);
        do {

            System.out.println("podaj liczbe:");
            liczba = in.nextInt();
            if (liczba == a) {
                System.out.println("Gratulacje");

            } else if (liczba < a) {
                System.out.println("Podales za mala wartosc");
            } else {
                System.out.println("Podales za duza wartosc");
            }
        } while (liczba != a);
    }
}
