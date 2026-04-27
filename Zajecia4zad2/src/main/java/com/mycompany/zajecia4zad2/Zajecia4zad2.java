/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia4zad2;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia4zad2 {

    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        String ciag = in.nextLine();
        char[] tab = new char[ciag.length()];
        for(int i=0;i<ciag.length();i++){
            tab[i]=ciag.charAt(i);
            
            

        }
        
        for(int i=ciag.length()-1;i>=0;i--){
            System.out.print(tab[i]);
        }
        
        
    }
}
