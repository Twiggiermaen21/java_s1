/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zad8;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zad8 {

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int liczba = in.nextInt();
       for(int i =1;i<=liczba;i++){
           if(liczba%i==0){
               System.out.println(i);
           }
       }
            
       
    }
}
