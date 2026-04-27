/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7zad4;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad4 {

    public static void main(String[] args) throws IOException {
        String nazwaWe = "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad4.txt";
        Scanner in = new Scanner(System.in);
        int przesun = in.nextInt();

        szyfruj(nazwaWe, przesun);
        System.out.println();
        deszyfruj(nazwaWe, przesun);

    }

    public static void szyfruj(String nazwaWe, int przesun) throws IOException {
        FileReader R = null;
        FileWriter W = null;
        try {
            R = new FileReader(nazwaWe);
            W = new FileWriter("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\_Zajecia7zad4.txt");
            int znak;
            while ((znak = R.read()) != -1l) {
                znak += przesun;
                if (znak < 97) {
                    znak += 26;
                }
                if (znak > 122) {
                    znak -= 26;
                }

                System.out.print((char) znak);
                W.write(znak);

            }

        } finally {
            if (R != null && W != null) {
                R.close();
            }
            W.close();

        }

    }

    public static void deszyfruj(String nazwaWe, int przesun) throws IOException {
        FileReader R = null;
        try {
            R = new FileReader("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\_Zajecia7zad4.txt");
            int znak;
            while ((znak = R.read()) != -1l) {
                znak = znak - przesun;
                if (znak < 97) {
                    znak += 26;
                }
                if (znak > 122) {
                    znak -= 26;
                }
                System.out.print((char) znak);
            }

        } finally {
            if (R != null) {
                R.close();
            }

        }

    }

}
