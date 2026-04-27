/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia4zad6;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia4zad6 {

    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        String tekst = in.nextLine();
        int n = in.nextInt();
        for(int i=0;i<tekst.length();i++){
            int liczba=tekst.charAt(i)+n;
            if(liczba>122){
                liczba=liczba-26;
            }else if(liczba<97){
                liczba=liczba+26;
            }
            
            char znak= (char)liczba;
            System.out.print(znak);
        }
        
        
    }
}
