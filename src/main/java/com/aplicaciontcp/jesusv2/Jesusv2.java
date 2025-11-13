/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.aplicaciontcp.jesusv2;

import java.util.Scanner;

/**
 *
 * @author B17-1-0207-018
 */
public class Jesusv2 {

    public static void main(String[] args) {
       
    
        double nota;
        
        System.out.println("Ingrese la nota del curso");
        
        Scanner capturanota = new Scanner(System.in);
        nota = capturanota.nextInt();
        
        if (nota >= 5){
            
            System.out.println("Felicidades aprobaste Fundamentos a la programacion");
        }
        
        if (nota >3 && nota <=5){
            
        
        System.out.println("Has aprobado Fundamentos a programacion");
        }
        
        if (nota >=3 && nota<= 3){
            
            System.out.println("felicitaciones aprobaste Fundamentos a la programacion");
        }
        if (nota<3){         
            System.out.println("Has aprobado Fundamentos a la progracmacion");
            
        }
            
            
            int opcion;
            System.out.println("elegir estado civil");
            
            System.out.println("Estado civil 1: Casado 2: Separado 3: viudo 4: Divorciado 5: Otro");
            
            Scanner capturaestado = new Scanner(System.in);
            opcion = capturaestado.nextInt();
            
            String estadocivil = "";
            
             switch(opcion)
             {
                case 0:
                    estadocivil= "Valor no especificado";
                break;
                
                case 1:
                    estadocivil= "Casado";
                    
                break;
                
                case 2:
                    estadocivil= "separado";
                
                break;
                
                case 3:
                    estadocivil= "viudo";
                    
                break;
                
                case 4:
                    estadocivil= "Divorciado";
                    
                break;
                
                case 5:
                    estadocivil= "Otro";
                    
                break;
                default:
                    estadocivil = "elija una opcion que este entre 1, 2, 3, 4, 5";
                    
                    
                    
                    
                    
                   
                   
                   
                   
                   
                
                 
            }
                System.out.println("el estado civil de la persona es" + estadocivil);
    
        int suma = 0;
        int i=0;
        while (suma<=100);
        
        {
          i ++;
          suma=suma+i;
            
          
        }
             System.out.println("la suma de i=1. "+i+" es" + suma);   
                
        }
        

    
    
    
    
    

    
    
    
    
    
    
    
    
    }
