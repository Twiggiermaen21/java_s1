/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.zajecia3zad3;

import java.util.Random;

/**
 *
 * @author Kacper
 */
public class Zajecia3zad3 {

    public static void main(String[] args) {
Random r = new Random();
int[][] tab= new int[5][5];
int min = Integer.MAX_VALUE;
int max= Integer.MIN_VALUE;
for(int i =0;i<5;i++){
for(int j=0;j<5;j++){
tab[i][j]=r.nextInt(11)-5;
}
}
for(int i =0;i<5;i++){
for(int j=0;j<5;j++){
System.out.print(tab[i][j]+ " ");
}
System.out.println();
}

for(int i =0;i<5;i++){
for(int j=0;j<5;j++){
if(tab[i][j]<min)min=tab[i][j];
}
System.out.println("Minimalne wartosci w wierszu "+i +": "+min);
min=Integer.MAX_VALUE;
}

for(int i =0;i<5;i++){
for(int j=0;j<5;j++){
if(tab[j][i]>max)max=tab[i][j];
}
System.out.println("Maksymalna wartosci w kolumnie "+i+ ": "+max);
max=Integer.MIN_VALUE;

}


}
}
    

