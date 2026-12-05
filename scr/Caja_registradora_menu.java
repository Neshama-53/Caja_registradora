package scr;

import java.util.Scanner;

public class Caja_registradora_menu {

    
    public int opcion_entrada; 
    
    public double precio_unitario;

    public int cantidad_productos;

    public double porcentaje_iva;

    public double porcentaje_descuento;

    public double subtotal__2;

    public double subtotal_con_descuento;


    public  void menu_programa() {

    Scanner teclado = new Scanner(System.in);


    System.out.println("bienvenido al programa de caja registradora basica");

    Caja_registradora_operaciones op = new Caja_registradora_operaciones();



    
    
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

            subtotal__2 = op.feature_calcular_subtotal(precio_unitario, cantidad_productos);

            System.out.println("el subtotal es"+subtotal__2);
        }

        if (opcion_entrada == 2) {

            System.out.println("selecciono la funcion de calcular iva, tenga en cuenta que debe haber calculado el subtotal");

            while (subtotal__2 <= 0) {

            System.out.println("el subtotal es 0, por favor introduzca su precio unitario");

            precio_unitario = teclado.nextDouble();

            System.out.println("introduzca la cantidad de productos");

            cantidad_productos = teclado.nextInt();

            subtotal__2 = op.feature_calcular_subtotal(precio_unitario, cantidad_productos);

            }


           
            double subtotal__2 = op.feature_calcular_subtotal(precio_unitario, cantidad_productos);

            double iva_2 = op.feature_calcular_iva(subtotal__2);

            System.out.println("el total de iva para la compra es"+iva_2);

                
                
            }

            
        

        if (opcion_entrada == 3) {

                while (subtotal__2 <= 0) {

                    System.out.println("el subtotal es 0, por favor introduzca su precio unitario");

                    precio_unitario = teclado.nextDouble();

                    System.out.println("introduzca la cantidad de productos");

                    cantidad_productos = teclado.nextInt();

                    subtotal__2 = op.feature_calcular_subtotal(precio_unitario, cantidad_productos);

                }

            System.out.println("ingrese el porcentaje de descuento");

            porcentaje_descuento = teclado.nextDouble();

            double descuento_calculado = op.feature_calcular_descuento(subtotal__2, porcentaje_descuento);

            subtotal_con_descuento = subtotal__2 - descuento_calculado;

            System.out.println("el descuento es " + descuento_calculado);
        
            System.out.println("el subtotal con descuento es " + subtotal_con_descuento);
        
        }

        if (opcion_entrada == 4) {

            while (subtotal__2 <= 0) {

            System.out.println("el subtotal es 0, por favor introduzca su precio unitario");

                precio_unitario = teclado.nextDouble();

                System.out.println("introduzca la cantidad de productos");

                cantidad_productos = teclado.nextInt();

                subtotal__2 = op.feature_calcular_subtotal(precio_unitario, cantidad_productos);

                }

        System.out.println("ingrese el porcentaje de descuento");

        porcentaje_descuento = teclado.nextDouble();

        double iva_calculado = op.feature_calcular_iva(subtotal__2);

        double descuento_calculado = op.feature_calcular_descuento(subtotal__2, porcentaje_descuento);

        double total_final = op.feature_calcular_total_final(subtotal__2, descuento_calculado, iva_calculado);

        System.out.println("el valor del IVA es " + iva_calculado);

        System.out.println("el valor del descuento es " + descuento_calculado);

        System.out.println("el total final a pagar es " + total_final);

        }

         
        
   

    } while (opcion_entrada != 5);

    System.out.println("cerrando programa...");

    teclado.close();



    
        


    }
    
}
