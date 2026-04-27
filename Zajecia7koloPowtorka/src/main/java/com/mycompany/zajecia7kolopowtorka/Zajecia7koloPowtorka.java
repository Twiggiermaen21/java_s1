/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7kolopowtorka;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Zajecia7koloPowtorka {

    public static void main(String[] args) throws IOException {
        String plik = "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7koloPowtorka.txt";

        BufferedReader br = null;

        try {
            String[] inicjaly = new String[6];
            for (int i = 0; i < 3; i++) {
                inicjaly[i] = "";
            }
            br = new BufferedReader(new FileReader(plik));
            String pom;
            int x = 0;
            while ((pom = br.readLine()) != null) {

                String[] tablicaslow = pom.split(" ");

                for (int i = 0; i < tablicaslow.length; i++) {
                    inicjaly[x] += tablicaslow[i].charAt(0) + ".";

                }
                x++;

            }

            for (int i = 0; i < 3; i++) {
                System.out.println(inicjaly[i]);
            }
        } finally {
            if (br != null) {
                br.close();
            }

        }

    }
}
