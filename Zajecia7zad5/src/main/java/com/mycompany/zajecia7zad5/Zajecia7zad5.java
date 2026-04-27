/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7zad5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import static java.lang.Math.abs;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad5 {

    public static void main(String[] args) throws IOException {
        String nazwaPliku = "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad5.txt";
        emerytura(nazwaPliku);

    }

    public static void emerytura(String nazwaPliku) throws IOException {
        BufferedReader br = null;
        FileWriter k = null;
        FileWriter m = null;
        try {
            br = new BufferedReader(new FileReader(nazwaPliku));
            m = new FileWriter("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\mezczyzni.txt");
            k = new FileWriter("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\kobiety.txt");

            String pom;
            while ((pom = br.readLine()) != null) {
                String[] tablicaslow = pom.split(" ");
                for (int i = 0; i < tablicaslow.length; i++) {
                    System.out.print(tablicaslow[i] + " ");
                }
                System.out.println();
                if (tablicaslow[2].equals("K")) {
int int_value=Integer.parseInt(tablicaslow[3]);
                    String Nazwisko_Imie = tablicaslow[1] + " " + tablicaslow[0] +" "+abs((int)(int_value -65))+ "\n";

                    k.write(Nazwisko_Imie );

                }else if(tablicaslow[2].equals("M")){
                    int int_value=Integer.parseInt(tablicaslow[3]);
                    String Nazwisko_Imie = tablicaslow[1] + " " + tablicaslow[0] +" "+abs((int)(int_value -65))+ "\n";

                    m.write(Nazwisko_Imie );

                }
            }

        } finally {
            if (br != null && k != null &&m!=null) {
                br.close();
                k.close();
                m.close();
            }

        }

    }
}
