/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.pde_zad1;

import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class PDE_zad1 {

    public static void main(String[] args) throws IOException {
        String[] tab1={"internet","onet","opera"};
        String[] tab2={"","",""};
        int[] tab3={0,0,0};
     String nazwaPortalu= "C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\PDE_ZAD1.txt";
       MenedzerHasel menadzer = new MenedzerHasel(tab1, tab2, tab3);
       menadzer.zaszyfrujHaslo("onet", "dupa123");
             menadzer.zaszyfrujHaslo("internet", "elo");
                   menadzer.zaszyfrujHaslo("opera", "123");
       menadzer.wypisz();
       
        System.out.println(menadzer.odszyfruj(nazwaPortalu)); 
       menadzer.zapiszDoPlikuTekstowego(nazwaPortalu);
        
    }
}
