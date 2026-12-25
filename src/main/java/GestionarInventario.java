/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nouha
 */
import java.util.Scanner;
import java.util.Arrays;
public class GestionarInventario {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Introduce cuantos articulos quieres introducir: ");
        int articulos = sc.nextInt();
        sc.nextLine();
        String[] nombres = new String[articulos];
        int[] codigos = new int[articulos];
        int[] cantidades = new int[articulos];
        double[] precios = new double[articulos];
        int articulo1, id = 0;
        double price ;
        int articulosRegistrados=0;
        for(int i = 0; i < articulos; i++){
            System.out.println("Introduce el nombre del articulo: ");
            nombres[i] = sc.nextLine();
            
            System.out.println("-------------------------------------");
            System.out.println("Introduce la cantidad del articulo: ");
            articulo1 = sc.nextInt();
            sc.nextLine();
            while(articulo1 < 0){
                System.out.println("La cantidad no puede ser negativa, vuelve a introducir la cantidad: ");
                articulo1 = sc.nextInt();
                
                System.out.println("-------------------------------------");
            }
            cantidades[i] = articulo1;
            System.out.println("-------------------------------------");
            
            boolean repetido = true;
            while(repetido){
                System.out.println("Introduce el codigo del articulo: ");
                id = sc.nextInt();
                sc.nextLine();
                
                repetido = id <= 0;
                for(int j = 0; j < i; j++){
                    if(id == codigos[j]){
                        repetido = true;
                        break;
                    }
                }
                if(repetido){
                    
                    System.out.println("El codigo debe ser positivo, y no se puede repetir. Introduce el codigo de nuevo: ");
                    System.out.println("-------------------------------------");
                }
            }
            
                codigos[i] = id;
                System.out.println("-------------------------------------");
            
            
            System.out.println("Introduce el precio del articulo: ");
             price = sc.nextDouble();
            while(price <= 0){
                System.out.println("E precio debe ser mayor que cero. Vuelve a introduce el precio: ");
                price = sc.nextDouble();
                System.out.println("-------------------------------------");
            }
            precios[i] = price;
            System.out.println("-------------------------------------");
            articulosRegistrados++;
            System.out.println("________________________________________________");
            sc.nextLine();
        }
        System.out.println("Listado de los articulos");
        double valorTotal = 0;
        for(int i = 0; i < articulosRegistrados; i++){
            
            System.out.println("-------------------------------------");
            System.out.println("Codigo: " + codigos[i]);
            System.out.println("Producto: " + nombres[i]);
            System.out.println("Cantidad: " + cantidades[i] );
            System.out.println("Precio: " + precios[i]+"$");
            valorTotal = cantidades[i] * precios[i];
            System.out.println("El valor total " + valorTotal + "$");
            System.out.println("-El articulo: " + nombres[i] + ".     -Cantidad: " + cantidades[i] + ".    -Codigo: " + codigos[i]
            + ".     -Precio: " + precios[i] + "$.") ;

        }
            }
}
