/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recetas.y.compras.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import recetas.y.compras.modelo.Ingrediente;
import recetas.y.compras.modelo.NoPerecedero;
import recetas.y.compras.modelo.Perecedero;
import recetas.y.compras.modelo.Producto;
import recetas.y.compras.modelo.Receta;
import recetas.y.compras.persistencia.ConexionBD;
import recetas.y.compras.persistencia.ProductoDAO;
import java.sql.*;
/**
 *
 * @author hmyme
 */
public class RecetasYCompras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*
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


          Receta pasta = new Receta("Pasta Bolonesa", 4);
          
          Ingrediente macarrones = new Ingrediente("Macarrones",500,"Gramos", "Cereales");
          Ingrediente carne = new Ingrediente("Carne",300,"Gramos","Proteina");
          Ingrediente tomate = new Ingrediente ("Pasta de tomate",100,"ML","verdura");

          pasta.agregarIngrediente(macarrones);
          pasta.agregarIngrediente(carne);
          pasta.agregarIngrediente(tomate);

          System.out.println("Mostrar "+pasta);    
           
        Perecedero leche = new Perecedero("leche", 1, "Litro","Lacteos", LocalDate.now().plusDays(5));
        NoPerecedero arroz = new NoPerecedero("arroz",1,"kilo","Cereal",LocalDate.of(2027, 12, 15));
        ProductoDAO pdao = new ProductoDAO(); 
        
        try {
            System.out.println("Id de la leche antes: "+leche.getId()+ " Id del arroz antes: "+ arroz.getId());
            pdao.insertar(leche);
            pdao.insertar(arroz);
            
            System.out.println("Id de la leche despues: "+leche.getId()+ " Id del arroz despues: "+ arroz.getId());

        } catch (Exception e) {
               
            System.out.println("Ha ocurrido un error "+ e.getMessage());
     
        }*/  
        
        ProductoDAO pDAO = new ProductoDAO();
        
        try {
          List<Producto> lista = pDAO.listarTodos();
          
          for(Producto p: lista){
              
              
              System.out.println(p);
          }
        
          Producto p = pDAO.buscarPorId(2);
          if(p != null){
              
              System.out.println(p);
          }else{
              
              System.out.println("No se ha encontrado");
          }
            
        } catch (Exception e) {
            
            System.out.println("error en la base de datos: "+e.getMessage());
            
        }
        
        
        






        
        
        
    }
    
    
    
    
    

}
