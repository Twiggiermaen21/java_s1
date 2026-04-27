/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pde_zad1;

import com.sun.tools.javac.Main;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 *
 * @author kacpe
 */
public class MenedzerHasel   {
    public String[] nazwyPortali;
    public String[] zaszyfrowaneHasla;
    public int[] losoweDane;
    
    
    public MenedzerHasel(String[]tabNazwyPortali, String[]tabZaszyfrowaneHasla,int[]tablosoweDane){
        this.nazwyPortali=tabNazwyPortali;
        this.zaszyfrowaneHasla=tabZaszyfrowaneHasla;
 this.losoweDane=tablosoweDane;
            
        }
    Random rand= new Random();
public void zaszyfrujHaslo(String nazwaPortalu, String haslo){
    int indeks = 0;
    for (int i = 0; i < nazwyPortali.length; i++) {
        if(nazwaPortalu==nazwyPortali[i]){
            indeks=i;
        }
    }
    
    int pom = rand.nextInt(19)+1;
    losoweDane[indeks]=pom;
    
    
    String zaszyfrowanehaslo="";
    for (int i = 0; i < haslo.length(); i++) {
        char litera= (char) (haslo.charAt(i)+pom);
    zaszyfrowanehaslo+=litera;
        
    }

    zaszyfrowaneHasla[indeks]=zaszyfrowanehaslo;
    
}

public String odszyfruj(String nazwaPortalu){
    String haslo="";
    int indeks=0;
        for (int i = 0; i < nazwyPortali.length; i++) {
        if(nazwaPortalu==nazwyPortali[i]){
            indeks=i;
        }
    }
        
    for (int i = 0; i < zaszyfrowaneHasla[indeks].length(); i++) {
char znak=(char) (zaszyfrowaneHasla[indeks].charAt(i)-losoweDane[indeks]);
        haslo+=znak;
    }
        
    
    
    return haslo;
}
public void zapiszDoPlikuTekstowego(String nazwaPliku) throws IOException{
    FileWriter w= null;
    try{
        w= new FileWriter(nazwaPliku);
        
        for(int i=0;i<nazwyPortali.length;i++){
            w.write(nazwyPortali[i]+"  "+zaszyfrowaneHasla[i]+" "+losoweDane[i]+"\n");
        
        }
        
        
    }finally{
        if(w!=null){
            w.close();
        }
        
    }
    
    
    
}




public void wypisz(){
    for (int i = 0; i < nazwyPortali.length; i++) {
        System.out.print(nazwyPortali[i]+ "       ");
        System.out.print(zaszyfrowaneHasla[i]+"    ");
        System.out.print(losoweDane[i]);
        System.out.println("");
    }
    
    
    
    
}



    
    }
    
    

