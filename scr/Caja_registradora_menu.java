package scr;

import java.util.Scanner;

public class Caja_registradora_menu {
    public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);


    System.out.println("bienvenido al programa de caja registradora basica");


    int opcion_entrada; 
    
    int precio_unitario;

    int cantidad_productos;

    double porcentaje_iva;

    double porcentaje_descuento;


    
    
    do {
        System.out.println("ingrese 1 para calcular subtotal");

        System.out.println("ingrese 2, para calcular IVA");

        System.out.println("ingrese 3, para calcular descuentos");

        System.out.println("ingrese 4, para calcular total final");

        System.out.println("ingrese 5, para salir del programa");



         opcion_entrada = teclado.nextInt();



        

        if (opcion_entrada < 1 || opcion_entrada > 5) {

            System.out.println("ingreso un dato invalido intentelo de nuevo");

            opcion_entrada = teclado.nextInt();
            
        }

        if (opcion_entrada == 1) {

            System.out.println("ingrese el precio unitario del producto");

            precio_unitario = teclado.nextInt();

            System.out.println("ingrese la cantidad de productos vendidos");

            cantidad_productos = teclado.nextInt();
        }

        if (opcion_entrada == 2) {

            //aqui va el subtotal

            System.out.println("ingrese el porcentaje de iva");

            porcentaje_iva = teclado.nextDouble();
        }

        if (opcion_entrada == 3) {

            //aqui va el subtotal

            System.out.println("ingrese el porcentaje de descuento");

            porcentaje_descuento = teclado.nextDouble();
            
        }

        if (opcion_entrada == 4) {

            //aqui va subtotal

            // no se si aqui se refiere con valor de iva si el porcentaje o el total del precio con iva

            // valor del descuento total

            
            
        }
         

        
   

    } while (opcion_entrada != 5);

    System.out.println("cerrando programa...");

    teclado.close();



    
        


    }
    
}
