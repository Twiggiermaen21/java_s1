/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zad12;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad12 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a, b;
        int pom = 0;
        a = in.nextInt();
        b = in.nextInt();
        while (a >= 5) {
            a = a - 5;
            pom++;
        }
        if(pom!=0){
        System.out.println(pom + "x 5zl");
        }
        pom = 0;
        while (a >= 2) {
            a = a - 2;
            pom++;
        }
        if(pom!=0){
        System.out.println(pom + "x 2zl");
        }
        pom = 0;
        while (a >= 1) {
            a = a - 1;
            pom++;

        }
        if(pom!=0){
        System.out.println(pom + "x 1zl");
        }
        while (b >= 50) {
            b = b - 50;
            pom++;
        }
        if(pom!=0){
        System.out.println(pom + "x 50 gr");
        }
        pom = 0;
        while (b >= 20) {
            b = b - 20;
            pom++;
        }
        if(pom!=0){
        System.out.println(pom + "x 20 gr");
        }
        pom = 0;
        while (b >= 10) {
            b = b - 10;
            pom++;

        }
        if(pom!=0){
        System.out.println(pom + "x 10 gr");
        }
         pom = 0;
        while (b >= 5) {
            b = b - 5;
            pom++;
    }
        if(pom!=0){
         System.out.println(pom + "x 5 gr");
        }
         pom = 0;
        while (b >= 2) {
            b = b - 2;
            pom++;
        }
        if(pom!=0){
             System.out.println(pom + "x 2 gr");
        }
         pom = 0;
        while (b >= 1) {
            b = b - 1;
            pom++;
        }
        if(pom!=0){
            System.out.println(pom + "x 1 gr");
        }
    }
}
