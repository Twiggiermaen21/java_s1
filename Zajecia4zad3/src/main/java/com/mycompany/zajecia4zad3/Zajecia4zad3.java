/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia4zad3;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia4zad3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String ciag = in.nextLine();
        char[] tab = new char[ciag.length()];
        for (int i = 0; i < ciag.length(); i++) {
            tab[i] = ciag.charAt(i);
            System.out.println(tab[i]);
        }
        int pom = 0;

        int y = ciag.length() - 1;
        System.out.println(y);
        for (int i = 0; i < ciag.length(); i++) {
            if (tab[i] == tab[y]) {
                pom++;
            }

            y--;
        }

        System.out.println(pom);

        if (pom == ciag.length()) {
            System.out.println("ciag jest palindronem");

        } else {
            System.out.println("ciag nie jest palindromem");
        }
    }
}
