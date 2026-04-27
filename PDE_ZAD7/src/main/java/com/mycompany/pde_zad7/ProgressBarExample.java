/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pde_zad7;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JProgressBar;

/**
 *
 * @author kacpe
 */
 
public class ProgressBarExample extends JFrame{    
JProgressBar jb;    
int i=100,num=0;     
ProgressBarExample(){    
jb=new JProgressBar(0,100);    
jb.setBounds(40,40,160,30);         
jb.setValue(0);    
jb.setStringPainted(true);    
jb.setForeground(Color.red);
jb.setBackground(Color.BLACK);

add(jb);    
setSize(250,150);    
setLayout(null);    
}    
public void iterate(){    
while(i>0){    
  jb.setValue(i);    
  i=i-10;    
  try{Thread.sleep(1000);}catch(Exception e){}    
}  

}    
}


