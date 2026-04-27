/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia7zad3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad3 {
    
    public static void main(String[] args) throws IOException {
        String nazwaPliku =  "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad3.txt";
        
        
        
        Zajecia7zad3.sumujIZapisz(nazwaPliku);
    }
    
    public static void sumujIZapisz(String nazwaPliku) throws IOException {
        BufferedReader br = null;
       FileWriter w = null;
        try {
            br = new BufferedReader(new FileReader(nazwaPliku));
            w = new FileWriter(nazwaPliku,true);
           String pom;
           int suma=0;
            while ((pom = br.readLine()) != null) {
               int int_value=Integer.parseInt(pom);
               suma+=int_value;
               
            }
                System.out.print(suma+1);
                
                w.write("\n"+(int)(suma +1));
            
        } finally {
            if (br != null && w!=null) {
                br.close();
                w.close();
            }
            
        }
        
    }
}
