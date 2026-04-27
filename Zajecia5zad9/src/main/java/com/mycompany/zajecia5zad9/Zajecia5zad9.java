/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia5zad9;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad9 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String tekst = in.nextLine();
        podzielNaSlowa(tekst);

    }

    public static String[] podzielNaSlowa(String tekst) {

        String[] tablicaSlow = tekst.split(" ");
        for (int i = 0; i < tablicaSlow.length; i++) {
            System.out.println(tablicaSlow[i]);
        }
        return tablicaSlow;
    }
}
