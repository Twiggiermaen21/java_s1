/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia7zad8;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Zajecia7zad8 {

    public static void main(String[] args)throws IOException{
        BufferedReader br = null;
        FileWriter w = null;
        br = new BufferedReader (new FileReader("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad8.txt"));
        w = new FileWriter("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\Zajecia7zad8html.html");
        try{
            w.write("<!DOCTYPE html>\n" +
"<html lang=\"en\">\n" +
"<head>\n" +
"<meta charset=\"utf-8\">\n" +
"<title>Tytuł</title>\n" +
"</head>\n" +
"<body>");
            String pom;
        int hasztag=0;
        int kropka=0;
            while((pom=br.readLine())!=null){
                String[] tablicaSlow = pom.split(" ");
for (int i = 0; i < tablicaSlow.length; i++) {
    
             
 

for(int j=0;j<tablicaSlow[i].length();j++){
    if(tablicaSlow[i].contains("#")==true){
        hasztag++;
    }
    if(tablicaSlow[i].contains(".")==true){
        kropka++;
    }
    
}
      System.out.print(tablicaSlow[i]);          
                
            }
                System.out.println(" hasztag"+hasztag+"korpka"+kropka);
                hasztag=0;
                kropka=0;
            }
            
        }finally{
            if(br!=null && w!=null){
                br.close();
                w.close();
                
            }
        }
        
    }
}
