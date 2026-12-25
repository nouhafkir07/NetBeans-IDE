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
public class Ejercicio_de_consolidacion {
    static Scanner sc = new Scanner(System.in);
    static String[] nombre = new String[30];
    static String[] apellido1 = new String[30];
    static String[] apellido2 = new String[30];
    static int cantidad_De_Alumnos = 0;
    
    static int id[] = new int[30];
    public static void main(String[] args){
        registrarAlumnos();
        registrarAlumnos();
        mostrarAlumnos();
    }
    public static void registrarAlumnos(){
        if(cantidad_De_Alumnos < nombre.length){
            System.out.println("Introduce el nombre: ");
                nombre[cantidad_De_Alumnos] = sc.nextLine();
            System.out.println("Introduce el primer apellido: ");
                apellido1[cantidad_De_Alumnos] = sc.nextLine();
            System.out.println("Introde el segundo apellido: ");
                apellido2[cantidad_De_Alumnos] = sc.nextLine();
                id[cantidad_De_Alumnos] = cantidad_De_Alumnos + 1;
                cantidad_De_Alumnos++;
        }
        else{
            System.out.println("Limite alcanzado! No se puede registrar mas alumnos");
        }
    }
    public static void mostrarAlumnos(){
        if(cantidad_De_Alumnos > 0){    
            for(int i = 0; i < cantidad_De_Alumnos; i++){
                System.out.println("ID: " + id[i]);
                System.out.println("Alumno: " + nombre[i] + " " + apellido1[i] + " " + apellido2[i]);
            }
        }else{
            System.out.println("No hay ningun alumno registrado!");
        }    
    }
}
