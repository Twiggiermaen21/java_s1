/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia5zad7;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad7 {

    public static void main(String[] args) {
       Scanner in = new Scanner (System.in);
        String gdzie= in.nextLine();
        String co = in.nextLine();
        System.out.println( strfind(gdzie,co));
        
    }
    public static int strfind(String gdzie , String co){
        boolean czyZawiera=gdzie.contains(co);
        int indeks=0;
        if(czyZawiera==true){
             indeks=gdzie.indexOf(co);
        }else indeks = -1;
        return indeks;
    }
    
    
}
