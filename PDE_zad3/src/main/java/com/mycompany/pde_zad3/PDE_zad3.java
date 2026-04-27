/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.pde_zad3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class PDE_zad3 {

    public static void main(String[] args) throws IOException {
        String nazwapliku = "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\PDE_ZAD3.txt";
        String nazwapliku2 = "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\PDE_ZAD3A.txt";
        funkcja(nazwapliku, nazwapliku2);

    }

    public static void funkcja(String nazwapliku, String nazwapliku2) throws IOException {
        BufferedReader Reader = null;
        FileWriter W = null;

        try {
            Reader = new BufferedReader(new FileReader(nazwapliku));
            W = new FileWriter(nazwapliku2);
            double cena = 0.0;
            int Lkondygn = 0;
            String nazwa = null;
            String pom2 = null;
            double cenapozmianie = 0;
            String pom = "";
            while ((pom = Reader.readLine()) != null) {
                String[] tabpom = pom.split(" ");
                for (int i = 0; i < pom.length(); i++) {
                    nazwa = tabpom[0];
                    Lkondygn = Integer.parseInt(tabpom[1]);
                    cena = Double.valueOf(tabpom[2]);
                    cenapozmianie = cena * 1.15;

                }
                W.write(nazwa + "   ");
                W.write(Lkondygn + "   ");

                W.write(pom2.valueOf(cenapozmianie));
                W.write("\n");

            }

        } finally {
            if (Reader != null && W != null) {
                Reader.close();
                W.close();

            }

        }

    }

}
