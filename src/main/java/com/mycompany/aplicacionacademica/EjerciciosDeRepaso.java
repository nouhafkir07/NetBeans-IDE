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
public class EjerciciosDeRepaso {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        int[] numeros = new int[10];
        int length = numeros.length;
        //asignar el valor a cada elemento del array
        for(int i = 0; i < length; i++){
            System.out.println("Introduce el numero: ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("____________________________________________________");
        System.out.println("Los numeros introducidos son: " + Arrays.toString(numeros));
        System.out.println("____________________________________________________");
        int sumaDeNumeros = 0;
        //aqui sera el calculo de la suma y de la media de los numeros
        for(int i = 0; i < length; i++){
            sumaDeNumeros = sumaDeNumeros + numeros[i];
        }
        double media = sumaDeNumeros / length;
        System.out.println("La suma de todos los numeros es: " + sumaDeNumeros);
        System.out.println("____________________________________________________");
        System.out.println("La media de los numeros es: " + media);
        System.out.println("____________________________________________________");
        int negativos = 0;
        int positivos = 0;
        int ceros = 0; 
        for (int i = 0; i < length; i++){
            if(numeros[i] < 0){
                
                negativos ++;
            }
            if(numeros[i] > 0){
                positivos++;
            }
            if(numeros[i] == 0){
                ceros++;
            }
        }
        System.out.println("En los numeros introducidos, hay " + 
        ceros + " ceros, " + positivos + " positivos y " + negativos + " negativos");
        System.out.println("____________________________________________________");
        System.out.println("Introduce el numero que quieres buscar: ");
        int numero_A_buscar = sc.nextInt();
        boolean existe = false;
        for(int i = 0; i < length; i++){
            if(numero_A_buscar == numeros[i]){
                existe = true;
                System.out.println("____________________________________________");
                System.out.println("El numero aparece en: " + i);
            }
        }
        if(existe == false){
            System.out.println("________________________________________________");
            System.out.println("El numero que has introducido, no existe!");
        }
        int mayor = 0; 
        int menor = 0; 
        for (int i =1; i < length; i++){
            if(numeros[mayor] < numeros[i]){
                mayor = i;
            }
        }
        System.out.println("____________________________________________________");
        System.out.println("El numero mayor es " + numeros[mayor] + " y se encuentra en la posicion " + mayor);
        System.out.println("____________________________________________________");
        for (int i =1; i < length; i++){
            if(numeros[menor] > numeros[i]){
                menor = i;
            }
        }
        System.out.println("____________________________________________________");
        System.out.println("El numero menor es " + numeros[menor] + " y esta en la posicion" + menor);
        System.out.println("____________________________________________________");
        System.out.println("Ordenar el array de menor a mayor");//usando el metodo de la burbuja
        int auxiliar = 0; 
        for(int i = 0; i < length; i++){
            for(int j = 0; j < length - 1; j++){
                if(numeros[j] > numeros[j+1]){
                    auxiliar = numeros[j];
                    numeros[j] = numeros[j+1];
                    numeros[j+1] = auxiliar;
                }
            }
        }
        System.out.println("____________________________________________________");
        System.out.println("El array ordenado " + Arrays.toString(numeros));
        
    }
}
