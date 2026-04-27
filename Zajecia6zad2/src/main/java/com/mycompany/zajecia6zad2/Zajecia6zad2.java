/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia6zad2;

/**
 *
 * @author kacpe
 */
public class Zajecia6zad2 {

    public static void main(String[] args) {
          final int N=10;
        Lista l = new Lista(N);
        for(int i=0;i<N/2;i++){
                l.dodajElement((1<<i));
        }
        l.dodajElement(2);
        l.dodajElement(8);
        l.pisz();
        
            for(int i=0;i<N/2;i++){
                l.dodajElement((1<<i));
        }
             l.pisz();
       
        System.out.println("Po usunieciu powtorzen: ");
        l.pisz();
         
    }
}
