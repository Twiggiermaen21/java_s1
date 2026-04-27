/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia7kolopowtorka2;

/**
 *
 * @author kacpe
 */
public class Zajecia7koloPowtorka2 {

    public static void main(String[] args) {
        String[] nazwa={"Ibuprom","Aspiryna", "Apap"};
        double[] cena ={20.12,13.5,4,20};
        double[] refundacja={0.1, 0.25,0.5};
        
       Lekarstwa pom=new Lekarstwa(nazwa, cena, refundacja);
        pom.wyswietl();
       
        
        
    }
}
