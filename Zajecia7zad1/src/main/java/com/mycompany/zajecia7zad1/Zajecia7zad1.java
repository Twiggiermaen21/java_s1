/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7zad1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad1 {

    public static void main(String[] args) throws IOException {
        int tab[] = new int[3];
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad1.txt"));
            String pom;

            while ((pom = br.readLine()) != null) {
                System.out.println(pom);
                tab[0] += (int) (pom.length() + 1);

                for (int i = 0; i < pom.length(); i++) {
                    if (pom.charAt(i) == ' ') {
                        tab[1]++;
                    }
                }

                String[] tablicaslow = pom.split(" ");
                tab[2] += tablicaslow.length;
            }
        } finally {
            if (br != null) {
                br.close();
            }
        }
        System.out.println("liczba znakow: " + tab[0]);
        System.out.println("liczba bialych znakow: " + tab[1]);
        System.out.println("liczba slow: " + tab[2]);

    }

}
