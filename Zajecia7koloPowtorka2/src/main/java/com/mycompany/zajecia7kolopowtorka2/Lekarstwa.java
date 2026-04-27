/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zajecia7kolopowtorka2;

/**
 *
 * @author kacpe
 */
public class Lekarstwa {
    private String[] nazwa;
    private double[] cena;
    private double[] refundacja;
    
    public Lekarstwa(String[] nazwa,double[] cena, double[] refundacja){
        this.cena=cena;
        this.nazwa=nazwa;
        this.refundacja=refundacja;
        
    }
    
    
    
    public double Cena (String lek,boolean ubezpieczony){
      int pom=0;
        for(int i=0;i<nazwa.length;i++){
          if(lek.equals(nazwa[i])){
              pom=i;
          }
      }
        if(ubezpieczony==true){
            return cena[pom]-(cena[pom]*refundacja[pom]);
        }else return cena[pom];
        
    }
    
    public double kosztCalkowity(){
        double wynik = 0;
        for(int i=0;i<3;i++){
            wynik=wynik+cena[i];
        }
        
        
        
        return wynik;
    }
    
    public void wyswietl(){
        
        for(int i=0;i<3;i++){
        System.out.println(nazwa[i]+"  "+cena[i]+"   "+refundacja[i]);
        }
    }
    
    
    
}
