/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aplicacionacademica;

import java.util.Scanner;


/**
 *
 * @author nouha
 */

public class GestionDeAlumnosYNotas {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Introduce cuantos alumnos quieres registrar:");
        int cantidad = sc.nextInt();
        sc.nextLine();
        String[] nombres = new String[cantidad];
        double[] notas = new double [cantidad];
        double nota;
        int alumnosRegistrados = 0;
        for(int i = 0; i < cantidad; i++){
            System.out.println("Introduce el nombre del alumno: ");
            nombres[i] = sc.nextLine();
            
            System.out.println("Introduce la nota: ");
            //sc.nextLine();
            nota = sc.nextDouble();
            sc.nextLine();
            while(nota > 10 || nota < 0){
                System.out.println("La nota no es valida, vuelve a introducir una nota( Debe ser entre 0 y 10): ");
                nota = sc.nextDouble();
                sc.nextLine();
            }
            notas[i] = nota;
            alumnosRegistrados++;
        }
        for(int i = 0; i < alumnosRegistrados; i++){
            System.out.println("El alumno: " + nombres[i].toUpperCase() +"        " + ". Nota: " + notas[i]);
        }
        System.out.println("____________________________________________________");
        
        int notaMax = 0;
        int notaMin = 0; 
        for(int i = 1; i < alumnosRegistrados; i++){
            if(notas[notaMax] < notas[i]){
                notaMax = i;
            }
            if(notas[notaMin] > notas[i]){
                notaMin = i;
            }
            
        }
        double sumaDeNotas = 0;
        int aprobados = 0;
        int suspensos = 0;
        for (int i = 0; i < alumnosRegistrados; i++){
            if (notas[i] >= 5 ){
                aprobados++;
            }
            if(notas[i] < 5){
                suspensos++;
            }
            sumaDeNotas += notas[i];
        }
                double notaMedia = sumaDeNotas / alumnosRegistrados;
        System.out.println("La nota media de la clase es: " + notaMedia);
        System.out.println("____________________________________________________");
        System.out.println("----------------------------------------------------");
        System.out.println("____________________________________________________");
        System.out.println("El alumno con la nota mas alta es: " + nombres[notaMax].toUpperCase()
        + ", con una nota de: " + notas[notaMax]);
        System.out.println("____________________________________________________");
        System.out.println("El alumno con la nota mas baja es: " + nombres[notaMin].toUpperCase()
        + ", con una nota de: " + notas[notaMin]);
        System.out.println("____________________________________________________");
        System.out.println(aprobados + " Aprobados.               " + suspensos + " Suspendidos.");
        System.out.println("----------------------------------------------------");
        System.out.println("----------------------------------------------------");
        //sc.nextLine();
        System.out.println("Introduce el nombre del alumno que quieres buscar: ");
        String alumnoBuscado = sc.nextLine();
        
        boolean encontrado = false;
        for(int i  = 0; i < alumnosRegistrados; i++){
            if(alumnoBuscado.equalsIgnoreCase(nombres[i])){
                encontrado = true;
                System.out.println("El alumno: " + nombres[i].toUpperCase() +"    " + ". Nota: " + notas[i] + "   Posicion: " + i);
                break;
            }
        }
        if(encontrado == false){
            System.out.println("El alumno no se encuentra registrado!");
        }
        System.out.println("____________________________________________________");
        System.out.println("____________________________________________________");
        System.out.println("Introduce el nombre del alumno cuya nota quires modificar: ");
        
        String nombre = sc.nextLine();
        double notaNueva = 0;
        boolean existe = false;
        for(int i  = 0; i < alumnosRegistrados; i++){
            if(nombre.equalsIgnoreCase(nombres[i])){
                existe = true;
                System.out.println("Introduce la nueva nota: ");
                notaNueva = sc.nextDouble();
                while(notaNueva < 0 || notaNueva > 10){
                    System.out.println("La nota introducida no es valida."
                    + " Vuelve a introducir la nota(La nota debe ser entre 0 y 10): ");
                    notaNueva = sc.nextDouble();
                    
                }
             notas[i] = notaNueva;
            break;    
            }
            
        }
        if(existe == false){
            System.out.println("El alumno no se encuentra registrado!");
        }
        System.out.println("____________________________________________________");
        System.out.println("Alumnos y notas actualizadas: ");
        for(int i = 0; i < alumnosRegistrados; i++){
            System.out.println("El alumno: " + nombres[i].toUpperCase() +"        " + ". Nota: " + notas[i]);
        }
        
    }
}
