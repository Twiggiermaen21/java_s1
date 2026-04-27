/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad1;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int liczba=in.nextInt();
        System.out.println("Podaj liczbe calkowita dodatnia:");
        for(int i=0;i<liczba;i++){
            if( i%2==1){System.out.println(i);
                }
    }
}
}
