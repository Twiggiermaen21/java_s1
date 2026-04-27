/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7zad2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad2 {

    public static void main(String[] args) throws IOException {
        String nazwaPlikWe = "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad2a.txt";
        String nazwaPlikWy = "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad2b.txt";
        String slowo = "egzamin";
        Zajecia7zad2.szukaj(nazwaPlikWe, nazwaPlikWy, slowo);
        
    }

    public static void szukaj(String nazwaPlikWe, String nazwaPlikWy, String slowo) throws IOException {
        BufferedReader br = null;
        FileWriter zapis = null;
        try {
            br = new BufferedReader(new FileReader(nazwaPlikWe));
            zapis = new FileWriter(nazwaPlikWy);
            String pom;
            int zdanie = 0;
            while ((pom = br.readLine()) != null) {
                System.out.println(pom);
                zdanie++;
                String[] tablicaslow = pom.split(" ");
                for(int i = 0; i < tablicaslow.length; i++) {
                    if (tablicaslow[i].equals(slowo)|| tablicaslow[i].equals(slowo+".")) {
                        zapis.write(zdanie + ": " + pom+"\n");
                    }
                    
                }
                   
                
            }

        } finally {
            if (br != null && zapis != null) {
                br.close();
                zapis.close();

            }
        }

    }

}
