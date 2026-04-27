/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia3zad5;

import static java.lang.Math.abs;
import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia3zad5 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int liczba = in.nextInt();
        int[] tab = new int[32];
        int j = 0;
        int x=0;
        int stalaliczba=liczba;
        liczba = abs(liczba);
        while (liczba != 0) {
            
            tab[j] = liczba % 2;
            liczba = liczba / 2;
            j++;
            x++;
        }
        if(stalaliczba<0){
        for (int i =x-1; i >=0; i--) {
            if(tab[i]==0){
              tab[i]=1;
            }else tab[i]=0;

                
            }
        }
        
        if(stalaliczba < 0){
         System.out.print( "ZU1: "+"1.");
         for (int i =x-1; i >=0; i--){
             System.out.print(tab[i]);
         }
         System.out.println();
         System.out.print( "ZU2: "+"1.");
          for (int i =x-1; i >=0; i--){
             if(i==0){
                   System.out.print(tab[i]+1);
             }else System.out.print(tab[i]);
          }
        }else{
                  
                  System.out.print( "ZU1: "+"0.");
                    for (int i =x-1; i >=0; i--) {
            System.out.print(tab[i]);
                  }
         System.out.println();
          System.out.print( "ZU2: "+"0.");
                    for (int i =x-1; i >=0; i--) {
            System.out.print(tab[i]);
                  }
                  
         
         
          
     
       
        
         
         
        }
    }
}
