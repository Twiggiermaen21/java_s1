/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia5zad5;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad5 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str1 = in.nextLine();
        String str2 = in.nextLine();
        boolean wynik = startsWith(str1, str2);
        System.out.println(wynik);

    }

    public static boolean startsWith(String str1, String str2) {
        String pom = "";
        pom = str1.substring(0, str2.length());
        
        return str2.equals(pom);
    }

}
