/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aplicacionacademica;

/**
 *
 * @author nouha
 */
import java.util.Scanner;
public class AplicacionAcademica {
static Scanner sc = new Scanner (System.in);

          static int[] id = new int[25];

          static String[] nombre = new String[25];
          static String[] apellido1 = new String [25];
          static String[] apellido2 = new String [25];
          static int cantidadDeAlumnos = 0;
          
          static double[] nota1 = new double[25];
          static double[] nota2 = new double[25];
          static double[] nota3 = new double[25];
          
            
    public static void main(String[] args) {
        int opcion;
        do{
            System.out.println("Aplicacion Academica");
            System.out.println("");
            System.out.println("Para registrar un alumno,                                pulse '1' ");
            System.out.println("");
            System.out.println("Para ver los alumnos que estan registrados,              pulse '2' ");
            System.out.println("");
            System.out.println("Para consultar un alumno especifico,                     pulse '3' ");
            System.out.println("");
            System.out.println("Para modificar la nota de un alumno,                     pulse '4' ");
            System.out.println("");
            /*System.out.println("Para ver cuantos alumnos registrados hay, pulse '5' ");*/
            System.out.println("");
            System.out.println("Para salir,                                              pulse '0' ");
            System.out.println("");
            System.out.println("Elige la opcion que deseas");
            
            opcion = sc.nextInt();
            
            switch (opcion) {
                case 1:
                    System.out.println("Cuantos alumnos quiere registrar: ");
                    int alumnosARegistrar = sc.nextInt();
                    numeroDeAlumnosA_Registrar(alumnosARegistrar);
                    break;
                    
                case 2:
                    mostrarAlumnos();
                    break;
                    
                case 3:
                    System.out.println("Introduce el ID del alumno que quieres consultar: ");
                    int idAlumnado = sc.nextInt();
                    sc.nextLine();
                    buscarAlumno(idAlumnado);
                    break;
                case 4: 
                    System.out.println("Introduce el ID del alumno: ");
                    int id_alumno = sc.nextInt();
                    sc.nextLine();
                    modificarNotas(id_alumno);
                    break;
                    
            
                    
            }
             if(opcion < 0 || opcion > 4){
                        System.out.println("La opcion no es correcta!");
                    }
        } while(opcion != 0);

    }
            public static void registrarAlumnos(){
            //aqui es donde se hace la registracion de los alumnos
            if(cantidadDeAlumnos < nombre.length){
                System.out.println("---------------------------------");
                            System.out.println("Introduce el nombre: ");            
                nombre[cantidadDeAlumnos] = sc.nextLine();
                sc.nextLine();
            System.out.println("Introduce el primer apellido: ");
                apellido1[cantidadDeAlumnos] = sc.nextLine();
                sc.nextLine();
            System.out.println("Introduce el segundo apellido: ");
                apellido2[cantidadDeAlumnos]= sc.nextLine();
                sc.nextLine();
                System.out.println("----------------------------------");
                sc.nextLine();
            System.out.println("Introduce la nota de la primera evaluacion: ");
                nota1[cantidadDeAlumnos] = sc.nextDouble();
                sc.nextLine();
            System.out.println("Introduce la nota de la segunda evalluacion: ");
                nota2[cantidadDeAlumnos] = sc.nextDouble();
                sc.nextLine();
            System.out.println("Introduce la nota de la tercera evaluacion: ");
                nota3[cantidadDeAlumnos] = sc.nextDouble();
                sc.nextLine();
                id[cantidadDeAlumnos] = cantidadDeAlumnos +1;
            cantidadDeAlumnos++;
            }
            else{
                System.out.println("Limite alcanzado! No se puede registrar mas alumnos");
            }
        }
            public static void mostrarAlumnos(){//Añado este metodo para mostrar los resultados por pantalla
                if(cantidadDeAlumnos == 0){
                    System.out.println("No hay ningun alumno registrado");
                }
                else{
                    for(int i = 0; i < cantidadDeAlumnos; i++){
                        System.out.println("ID: " + id[i]);
                        System.out.println("Alumno: " + nombre[i] + " " +  apellido1[i] + " " + apellido2[i]);
                        System.out.println("Nota de la primera evaluacion: " + nota1[i]);
                        System.out.println("Nota de la segunda evaluacion: " + nota2[i]);
                        System.out.println("Nota de la tercera evaluacion: " + nota3[i]);
                        System.out.println("La media es: " + ((nota1[i] + nota2[i] + nota3[i]) / 3));
                        System.out.println("--------------------------");
                    }
                    System.out.println("Los alumnos registrados son: " + cantidadDeAlumnos);
                }
            }
            public static void buscarAlumno(int identificador){
                /*System.out.println("Introduce el identificador del alumno: ");
                int identificador = sc.nextInt();*/
                boolean alumnoEncontrado = false;
                for(int i = 0; i < cantidadDeAlumnos; i++){
                    if(id[i] == identificador){
                        alumnoEncontrado = true;
                        System.out.println("ID: " + id[i]);
                        System.out.println("Alumno: " + nombre[i] + " " +  apellido1[i] + " " + apellido2[i]);
                        System.out.println("Nota de la primera evaluacion: " + nota1[i]);
                        System.out.println("Nota de la segunda evaluacion: " + nota2[i]);
                        System.out.println("Nota de la tercera evaluacion: " + nota3[i]);
                        System.out.println("La media es: " + ((nota1[i] + nota2[i] + nota3[i]) / 3));
                    }
                }
                if(alumnoEncontrado == false){
                    System.out.println("No existe ningun alumno con el identificador introducido!");
                }
            }
            
            public static void modificarNotas(int alumnoID){
                /*System.out.println("Introduce el ID del alumno: ");
                int alumnoID = sc.nextInt();*/
                
                boolean alumnoEncontrado = false;
                
                for(int i = 0; i < cantidadDeAlumnos; i++){
                    if(alumnoID == id[i]){
                        alumnoEncontrado = true;
                        System.out.println("Nota de la primera evaluacion: ");
                        nota1[i] = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Nota de la segunda evaluacion: ");
                        nota2[i] = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Nota de la tercera evaluacion: ");
                        nota3[i] = sc.nextDouble();
                        sc.nextLine();
                    }
                }
                if(alumnoEncontrado == false){
                    System.out.println("No existe nungun alumno con el identificador introducido!");
                }
            }
            public static int numeroDeAlumnosA_Registrar( int a){
                for(int i = 1; i <= a; i++){
                    registrarAlumnos();
                }
                return a;
            }
}
