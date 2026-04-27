/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7zad7;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad7 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = null;
        FileWriter w = null;
        br = new BufferedReader(new FileReader("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad7.txt"));
        w = new FileWriter("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad7html.txt");
        try {
            String linia;
            String poczatek = "<html><body>" + "\n" + "<table>" + "\n";
            String koniec = "</table>" + "\n" + "</body></html>";

            System.out.print(poczatek);
            w.write(poczatek);
            while ((linia = br.readLine()) != null) {
                System.out.print("<tr>");
                w.write("<tr>");
                String[] tablicaslow = linia.split(" ");
                for (int i = 0; i < tablicaslow.length; i++) {
                    System.out.print("<td>" + tablicaslow[i] + "</td>");
                    w.write("<td>" + tablicaslow[i] + "</td>");
                }

                System.out.println("</tr>");
                w.write("</tr>"+"\n");
            }

            System.out.print(koniec);
            w.write(koniec);
        } finally {
            if (br != null&&w!=null) {
                br.close();
                w.close();

            }

        }

    }
}
