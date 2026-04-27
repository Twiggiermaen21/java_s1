/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.zajecia5zad4;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();
String wynik=flipCase(text);
        System.out.println(wynik);

    }

  public static String flipCase(String text) {
	String tekst = "";
	char nowyZnak;
	
	for (int i = 0; i < text.length(); i++) {
		if (Character.isUpperCase(text.charAt(i))) {
			nowyZnak = Character.toLowerCase(text.charAt(i));
		} else {
			nowyZnak = Character.toUpperCase(text.charAt(i));
		}
		tekst += nowyZnak;
	}
	
	return tekst;
}

}
