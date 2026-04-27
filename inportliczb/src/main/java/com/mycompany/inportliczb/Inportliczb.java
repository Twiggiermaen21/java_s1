/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.inportliczb;

import java.io.DataInputStream;
import java.io.FileInputStream;

import java.io.IOException;

/**
 *
 * @author kacpe
 */
public class Inportliczb {

    public static void main(String[] args) throws IOException{
  DataInputStream  r= null;
        try{
      r = new DataInputStream(new FileInputStream("C:\\Users\\kacpe\\OneDrive\\Dokumenty\\pliki_programy\\importliczb.txt"));
            
     int pom=0;
             
            while((pom=r.readInt())!=0){
            System.out.println(pom);
            }
            
        }finally{
            if(r!=null){
                r.close();
            }
            
            
        }
        
        
        
    }
}
