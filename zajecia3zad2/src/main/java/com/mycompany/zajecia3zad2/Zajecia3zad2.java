/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia3zad2;

import java.util.Random;

/**
 *
 * @author Kacper
 */
public class Zajecia3zad2 {

    public static void main(String[] args) {
      Random r = new Random();
int[] tab = new int[20];
int pom=0;
int x=1;
for(int i=0;i<20;i++){
tab[i]=r.nextInt(10)+1;
}
for(int i=0;i<20;i++){
System.out.print(tab[i]+ "   ");

}
System.out.println();
for(int j=1;j<=10;j++){
for(int i=0;i<20;i++){
if(tab[i]==x)pom++;
}
System.out.println(x+ " - "+ pom);
pom=0;
x++;
}
}
}

