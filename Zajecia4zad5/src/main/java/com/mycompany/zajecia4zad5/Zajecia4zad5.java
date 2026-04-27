/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia4zad5;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia4zad5 {

    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        String wyrazenie = in.nextLine();
        int pom=0;
        for(int i=0;i<wyrazenie.length();i++){
            if(wyrazenie.charAt(i)=='('){
                pom++;
            }else if(wyrazenie.charAt(i)==')'){
            pom--;
        }
        }
        if(pom==0){
        System.out.println("ok");
        }else System.out.println("blad");
        
        }

}
