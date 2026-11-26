/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recetas.y.compras.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import recetas.y.compras.modelo.NoPerecedero;
import recetas.y.compras.modelo.Perecedero;
import recetas.y.compras.modelo.Producto;
import recetas.y.compras.persistencia.ConexionBD;

/**
 *
 * @author hmyme
 */
public class RecetasYCompras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try {
            
            ConexionBD.conectar();
            
            System.out.println("---Te has conectado a la base de datos---");
            
            
            
        } catch (Exception e) {
            
            System.out.println("La conexion no se ha realizado "+ e.getMessage());
        }
        
       Perecedero leche = new Perecedero("leche", 1, "Litro","Lacteos", LocalDate.now().plusDays(5));
              Perecedero yogurt = new Perecedero("yogurt", 1, "unidad","Lacteos", LocalDate.now().minusDays(2));

              NoPerecedero arroz = new NoPerecedero("arroz",1,"kilo","Cereal",LocalDate.of(2027, 12, 15));
              
              List<Producto> despensa = new ArrayList<>();
             despensa.add(leche);
             despensa.add(yogurt);
             despensa.add(arroz);

         for(Producto p : despensa){
             
             System.out.println(p+" Disponible: "+p.estaDisponible());
             System.out.println(p.ToLineaExportar());
             
         }









              
              System.out.println(leche.ToLineaExportar());
              System.out.println(yogurt.ToLineaExportar());
              System.out.println(arroz.ToLineaExportar());
    }
    
}
