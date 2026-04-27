/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia4zad1;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia4zad1 {

    public static void main(String[] args) {
  Scanner in = new Scanner(System.in);
  String ciag=in.nextLine();
  int pom =0;
    char pobranyZnak = ciag.charAt(ciag.length()-1);
                System.out.println("ostatni znak ciagu: " +pobranyZnak);
                for(int i=0;i<ciag.length();i++){
                    if(ciag.charAt(i)==pobranyZnak)pom++;
                        
                }
                System.out.println("liczba powtorzen ostatanieog znaku: "+pom);
    }
}
