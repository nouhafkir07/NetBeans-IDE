/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aplicacionacademica;

/**
 *
 * @author nouha
 */
import java.util.Scanner;
import java.util.Arrays;
public class Temperaturas {
    static Scanner sc = new Scanner(System.in);
    
    public static void main (String[] args){
        //System.out.println("Cuantas temperaturas quieres introducir: ");
        int numTemperaturas = sc.nextInt();
        sc.nextLine();
        
        double[] lasTemperaturas = new double[7];
        int contadorTemperaturas = 0;
        double sumaTemperaturas = 0;
        for(int i = 0; i < lasTemperaturas.length; i++){
            System.out.println("Introduce la temperatura: ");
            lasTemperaturas[i] = sc.nextDouble();
            contadorTemperaturas++;
        }
        /*int dias = sc.nextInt(); //iba a usar el switch para introducir la temperatura de cada dia pero supongo que no me va a funcionar
        switch (dias){
            case 1:
                
        }*/
        System.out.println("Las temperaturas que has introducido: " + Arrays.toString(lasTemperaturas));
        System.out.println("--------------------------------------");
        double temperaturaMedia = 0;
        int temperaturaMax = 0;
        int temperaturaMin = 0;
        for(int i = 0; i < lasTemperaturas.length; i++){
            if(lasTemperaturas[temperaturaMax] < lasTemperaturas[i]){
                temperaturaMax = i;
            }
            if(lasTemperaturas[temperaturaMin] > lasTemperaturas[i]){
                temperaturaMin = i;
            }
            
            
            
            sumaTemperaturas = sumaTemperaturas +lasTemperaturas[i];
            
            
        }
        temperaturaMedia = (sumaTemperaturas / contadorTemperaturas);
        System.out.println("La temperatura media es: " + temperaturaMedia);
        System.out.println("---------------------------------------------------------------");
        System.out.println("La temperatura maxima es: " + lasTemperaturas[temperaturaMax]);
        System.out.println("---------------------------------------------------------------");
        System.out.println("La temperatura minima es: " + lasTemperaturas[temperaturaMin]);
        int temperaturaSuperiorAlaMedia = 0;
        for(int i = 0; i < lasTemperaturas.length; i++){
            if(temperaturaMedia < lasTemperaturas[i]){
                temperaturaSuperiorAlaMedia++;
            }
        }
        System.out.println("Los dias superiores a la media son: " + temperaturaSuperiorAlaMedia);
    
    }
}
