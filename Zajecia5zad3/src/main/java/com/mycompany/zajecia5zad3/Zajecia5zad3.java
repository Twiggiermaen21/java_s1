/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia5zad3;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();
        char z = in.next().charAt(0);
                int wynik=  strpos(text,z);
        System.out.println(wynik);
        
        
    }
    public static int strpos(String text, char z){
       int indeks=0;
        for(int i=0;i<text.length();i++){
             indeks=text.indexOf(z);
        }
        
        return indeks;
    }
    
}
