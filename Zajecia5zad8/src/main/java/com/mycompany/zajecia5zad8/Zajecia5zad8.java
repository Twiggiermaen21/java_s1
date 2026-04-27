/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia5zad8;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad8 {

    public static void main(String[] args) {
       Scanner in = new Scanner (System.in);
       String text = in.nextLine();
       System.out.println(wordCount(text));
        
        
    }
    public static int wordCount(String text){
        int pom=1;
        for(int i=0;i<text.length();i++){
            boolean bialy = Character.isWhitespace(i);
            if(bialy==true)pom++;
        }
        
        return pom;
    }
    
    
}
