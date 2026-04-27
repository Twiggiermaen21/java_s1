/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7zad6;

import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad6 {
    
    
    
    
    
//Zadanie 7 
    
    
    
    
    public static void main(String[] args) throws IOException {
        FileReader r = null;

        try {
            r = new FileReader("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\76-0.txt");
            int znak;
            int[] tab = new int[26];
            while ((znak = r.read()) != -1) {

                for (int i = 0; i < 26; i++) {
                    if (((znak - 97) == i) || ((znak - 65) == i)) {
                        tab[i]++;
                    }

                }
            }
            int max = 0;
            char znakmax = 0;
            for (int i = 0; i < 26; i++) {
                if (tab[i] > max) {
                    max = tab[i];
                    znakmax = (char) (i + 97);
                }

            }

            for (int i = 0; i < 26; i++) {
                System.out.print((char) (i + 97) + " ");
                int pom = tab[i] / 993;
                for (int j = 0; j < pom; j++) {
                    System.out.print("*");
                }
                for (int k = 0; k < 50 - pom; k++) {
                    System.out.print(" ");
                }
                System.out.println("  " + tab[i]);

            }
        } finally {
            if (r != null) {
                r.close();

            }

        }

    }
}
