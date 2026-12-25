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
public class GestionDeNotas {
    static Scanner sc = new Scanner (System.in);
    public static void main (String[] args){
         double[] notas = new double[8];
        double nota;
        int elementos_ocupados = 0;
        for (int i = 0; i < notas.length; i++){
            System.out.println("Introduce la nota: ");
            nota = sc.nextDouble();
            while(nota > 10 || nota < 0){//para controlar el rango de la nota
                System.out.println("Nota introducida no es valida. Introduce la nota de nuevo: ");
                nota = sc.nextDouble();
            }
            notas[i] = nota;
            elementos_ocupados++;
        }
        
        System.out.println("-------------------------------------------");
        
        double sumaDeNotas = 0;
        for(int i = 0; i < elementos_ocupados ; i++){
            sumaDeNotas = sumaDeNotas + notas[i];
        }
        System.out.println("Las notas introducidas son: " + Arrays.toString(notas));
        System.out.println("-------------------------------------------");
        
        double mediaDeNotas = sumaDeNotas / elementos_ocupados;
        System.out.println("La media de las notas es: " + mediaDeNotas );
        
        System.out.println("-------------------------------------------");
        
        int notaMax = 0;
        int notaMin = 0;
        for(int i = 1; i < elementos_ocupados ; i++){
            if(notas[notaMax] < notas[i]){
                notaMax = i;
            }
            if(notas[notaMin] > notas[i]){
                notaMin = i;
            }
        }
        System.out.println("La nota maxima "+ notas[notaMax] +" se encuentra en la posicio" + notaMax);
        System.out.println("_______________________________________________________________");
        System.out.println("La nota minima "+ notas[notaMin] +" se encuentra en la posicio" + notaMin);
        
        System.out.println("____________________________________________");
        //ordenar de menor a mayor
        
        double aux = 0;
        for(int i = 0; i < elementos_ocupados ; i++){
            for(int j = 0; j < (elementos_ocupados -1); j++){
                if(notas[j] > notas[j+1]){
                    aux =  notas[j];
                    notas[j] = notas[j+1];
                    notas[j+1] = aux;
                }
            }
        }
        System.out.println("Las notas en orden ascediente: " + Arrays.toString(notas));
        System.out.println("_____________________________________________________");
        
        //ordenar de mayor a menor
        System.out.println("Asi quedaria en orden descendiente: ");
        for(int i = elementos_ocupados - 1; i >= 0; i--){
            System.out.println(notas[i]);
        }
        
        System.out.println("____________________________________________________");
                
        System.out.println("____________________________________________________");
        
        System.out.println("Introduce la nota que quieres comprobar: ");
        double nota_a_comprobar = sc.nextDouble();
        boolean nota_existe = false;
        for(int i = 0; i < elementos_ocupados; i++){
            if(nota_a_comprobar == notas[i]){
                System.out.println("-------------------------------------------");
                nota_existe = true;
                System.out.println("Efectivamente, la nota si existe! ");
                break;
            }
        }
        if(nota_existe == false){
            System.out.println("-------------------------------------------");
            System.out.println("La nota que has introducido no existe!");
        }
        int aprobados = 0;
        int suspensos = 0;
        for(int i = 0; i < elementos_ocupados; i++){
            if(notas[i] >= 5){
                aprobados++;
                System.out.println("-------------------------------------------");
                System.out.println("El alumno " + i + " ha aprobado!");
            }
            else{
                suspensos ++;
                System.out.println("-------------------------------------------");
                System.out.println("El alumno "  + i + " ha suspendido!");
            }
        }
        System.out.println("-------------------------------------------");
        System.out.println(suspensos + " han suspendido y "+ aprobados + " han aprobado");
    
    }
}
