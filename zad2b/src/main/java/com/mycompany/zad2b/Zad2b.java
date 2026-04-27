/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad2b;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad2b {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Scanner in2 = new Scanner(System.in);
        int a = in.nextInt();
        int b = in2.nextInt();
        if (a < b) {
            do {
                System.out.println(a );
                a++;
            }    while(a<=b);
            

        } else {
            System.out.println("Zle liczby");
        }

    }
}
