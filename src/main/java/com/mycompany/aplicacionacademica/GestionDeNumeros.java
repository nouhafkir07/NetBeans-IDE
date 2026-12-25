/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aplicacionacademica;

/**
 *
 * @author nouha
 */
import static com.mycompany.aplicacionacademica.EjerciciosDeRepaso.sc;
import java.util.Arrays;
import java.util.Scanner;
public class GestionDeNumeros {
   static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
         int[] numeros = new int [10];
        System.out.println("De los 10 numeros que tienes, cuantos te gustaria registrar?");
        int cantidad = sc.nextInt();
        int contadorDeElementosOcupados = 0;
        
        if(cantidad <= 10 && cantidad >= 0){
            for(int i = 0; i < cantidad; i++){
                System.out.println("Introduce un numero: ");
                numeros[i] = sc.nextInt();
                contadorDeElementosOcupados++;
            }
            System.out.println("Los elementos ocupados son: " + contadorDeElementosOcupados);
            //para buscar
            System.out.println("Introduce el numero que quieres buscar: ");
            int numeroBuscado = sc.nextInt();
            boolean encontrado = false;
            for(int i = 0; i < cantidad; i++){
               System.out.println(numeros[i]);//esto es para mostrar los numeros que se han registrado en el array
               if(numeroBuscado == numeros[i]){
                   encontrado = true;
                   System.out.println("El numero ha sido encontrado en la posicion " + i);
                   break;
               }
            }
            if(encontrado == false){
                System.out.println("El numero que buscas no se encuentra registrado");
            }
            //para modificar el numero
            System.out.println("Introduce el numero que quires modificar: ");
            int numero_a_modificar = sc.nextInt();
            System.out.println("Introduce el numero por el cual lo quires sustituir: ");
            int numeroASustituir = sc.nextInt();
            int posicionDelNumero = -1;
            boolean numeroEncontrado = false;
            for(int i = 0; i < cantidad; i++){
                if(numero_a_modificar == numeros[i]){
                    numeroEncontrado = true;
                    posicionDelNumero = i;
                   numeros[posicionDelNumero] = numeroASustituir;
                    System.out.println("El numero ha sido modificado!");
                    System.out.println("El numero ha sido encontrado en " + posicionDelNumero + " y ha sido cambiado por " + numeros[posicionDelNumero]);
                   break;//el break para que solamente pase una vez 
                }
                
            }
            if(numeroEncontrado == false){
                System.out.println("El numero que quieres modificar no se encuentra registrado!");
            }
            
            System.out.println("-------------------------------------------------");
            //Ahora, el bucle para eliminar un elemento del array
            System.out.println("Introduce el numero que quieres borrar del array.");
            int elNumeroABorrar = sc.nextInt();
            int posicion = 0;
            boolean numero_a_borrar = false;
            for(int i = 0; i < cantidad; i++){
                if(elNumeroABorrar == numeros[i]){
                    numero_a_borrar = true;
                    posicion = i;
                    for (int j = posicion; j < cantidad - 1; j++){
                        numeros[j] = numeros[j + 1];
                    }
                    contadorDeElementosOcupados = contadorDeElementosOcupados - 1;
                    cantidad = cantidad - 1;
                    break;
                }
            }
            if(numero_a_borrar == false){
                System.out.println("El numero que quieres borrar no existe!");
            }
            
            //ahora mosrtrar como queda el array
            int[] nuevosNumeros = new int[cantidad];
            
            for (int i = 0; i < cantidad; i++){
                nuevosNumeros[i] = numeros[i]; 
            }
            System.out.println("El array actualizad ea : " + Arrays.toString(nuevosNumeros));
        }
        else{
            System.out.println("La cantidad introducida No es valida!");
        }
        

    

    }
}
