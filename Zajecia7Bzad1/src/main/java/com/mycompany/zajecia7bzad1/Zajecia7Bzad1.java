/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7bzad1;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Random;

/**
 *
 * @author kacpe
 */
public class Zajecia7Bzad1 {

    public static void main(String[] args) throws IOException {
        odwocKolejnosc();

    }

    public static void odwocKolejnosc() throws IOException {
        Random r = new Random();

        RandomAccessFile RAF = new RandomAccessFile("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7Bzad1.dat", "rw");
        int rand;
        for (int i = 0; i < 10; i++) {
            rand = r.nextInt(101);
            RAF.write(rand);

        }
        for (int i = 0; i < 10; i++) {
            RAF.seek(i);

            int odczyt = RAF.read();
            System.out.println(odczyt);
        }

        System.out.println("odwrocone");
        for (int i = 9; i >= 0; i--) {
            RAF.seek(i);

            int odczyt = RAF.read();
            System.out.println(odczyt);
        }
        RAF.close();

    }

}
