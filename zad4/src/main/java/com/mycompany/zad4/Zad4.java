/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad4;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad4 {

    public static void main(String[] args) {
Scanner in = new Scanner( System.in);
int liczba=0;
int suma=0;
while( (liczba= in.nextInt()) != 0){
    suma=suma+liczba;
}
System.out.println("Suma: "+ suma);
    }
}
