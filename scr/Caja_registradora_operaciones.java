
package scr;

public class Caja_registradora_operaciones {
    
    public double feature_calcular_subtotal(double precio_unitario, int cantidad) {

        double subtotal_1 = precio_unitario * cantidad;

        return subtotal_1;
    }
    
    public double feature_calcular_iva(double subtotal__2) {

        double iva = subtotal__2 * 0.19;

        return iva;

    }

     public double feature_calcular_descuento(double subtotal, double porcentaje_descuento) {

     double descuento = subtotal * (porcentaje_descuento / 100.0);

     return descuento;
     }

   

     public double feature_calcular_total_final(double subtotal, double descuento_calculado, double iva_calculado) {

     double total_final = subtotal - descuento_calculado + iva_calculado;

     return total_final;

     }
    
        
}

  
    


    

