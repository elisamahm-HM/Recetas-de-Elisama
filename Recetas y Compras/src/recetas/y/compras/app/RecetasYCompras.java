/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recetas.y.compras.app;

import recetas.y.compras.ui.MenuRecetas;
import recetas.y.compras.ui.MenuPrincipal;
import recetas.y.compras.ui.MenuProductos;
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
import java.util.Scanner;
import recetas.y.compras.persistencia.RecetaDAO;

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
     
        }  
        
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
        
        
        






        RecetaDAO rDAO = new RecetaDAO();
    
        try {
            Receta pasta = new Receta("Pasta Bolonesa","almuerzo", 4);
          
          Ingrediente macarrones = new Ingrediente("Macarrones",500,"Gramos", "Cereales");
          Ingrediente carne = new Ingrediente("Carne",300,"Gramos","Proteina");
          Ingrediente tomate = new Ingrediente ("Pasta de tomate",100,"ML","verdura");
            
            pasta.agregarIngrediente(macarrones);
            pasta.agregarIngrediente(carne);
            pasta.agregarIngrediente(tomate);
            
            rDAO.insertar(pasta);
            
            System.out.println("El id de la receta guardada es: "+ pasta.getId());
        } catch (Exception e) {
            System.out.println("Error al guardar la pasta "+ e.getMessage());
        }
     
         
       
        try{
            
           

    // Crear un objeto Receta
    Receta receta = new Receta("Arroz","almuerzo",4);

    // Asignar el ID de una receta que ya exista
    receta.setId(2);

    // Modificar los datos de la receta
    receta.setNombre("Arroz con pollo actualizado");
    receta.setTipo("Almuerzo");
    receta.setRaciones(4);

    // Crear ingredientes
    List<Ingrediente> ingredientes = new ArrayList<>();

    Ingrediente ing1 = new Ingrediente("Arrorz",200,"Gramos","Cereales");
    ing1.setNombre("Arroz");
    ing1.setCantidad(200);
    ing1.setUnidad("Gramos");

    Ingrediente ing2 = new Ingrediente("Pollo",500,"Gramos","Aves");
    ing2.setNombre("Pollo");
    ing2.setCantidad(500);
    ing2.setUnidad("Gramos");

    ingredientes.add(ing1);
    ingredientes.add(ing2);

    // Asignar los ingredientes a la receta
    receta.agregarIngrediente(ing2);

    // Crear el objeto DAO
    RecetaDAO dao = new RecetaDAO();

    // Ejecutar el método actualizar
    boolean resultado = dao.actualizar(receta);

    // Mostrar el resultado
    if (resultado) {
        System.out.println("Receta actualizada correctamente");
    } else {
        System.out.println("No se pudo actualizar la receta");
    }
}
            
            
            
         catch (Exception e) {
            
            System.out.println("error al actualizar "+e.getMessage());
        }
   
        
        try {
            

    // Crear el objeto DAO
    RecetaDAO dao = new RecetaDAO();

    // Indicar el ID de la receta que queremos eliminar
    int id = 2;

    // Ejecutar el método eliminar
    boolean resultado = dao.eliminar(id);

    // Mostrar el resultado
    if (resultado) {
        System.out.println("Receta eliminada correctamente");
    } else {
        System.out.println("No se pudo eliminar la receta");
    }
    
    
    
}
            
          
         catch (Exception e) {
            
            System.out.println("Error al eliminar: "+ e.getMessage());
        }
   
        
    

    // Crear un objeto ProductoDAO
    ProductoDAO dao = new ProductoDAO();

    // Crear un producto perecedero
    Perecedero producto = new Perecedero("Leche",5,"Litros","Lacteos",LocalDate.now().plusDays(5));

    // Asignar el ID de un producto existente
    producto.setId(1);

    // Modificar sus datos
    producto.setNombre("Leche actualizada");
    producto.setCantidad(5);
    producto.setUnidad("Litros");
    producto.setCategoria("Lácteos");

    // Asignar fecha de caducidad
    producto.setFechaCaducidad(
        LocalDate.of(2027, 5, 20)
    );

    // Ejecutar el método actualizar
    boolean resultado = dao.actualizar(producto);

    // Mostrar el resultado
    if (resultado) {
        System.out.println("Producto actualizado correctamente");
    } else {
        System.out.println("No se pudo actualizar el producto");
    }

    ProductoDAO dao = new ProductoDAO();

    // Crear producto no perecedero
     NoPerecedero producto = new NoPerecedero("Arroz",3,"Kg","Cereales",LocalDate.of(2027, 12, 15));

    producto.setId(2);
    producto.setNombre("Arroz actualizado");
    producto.setCantidad(3);
    producto.setUnidad("Kg");
    producto.setCategoria("Cereales");

    // Modificar consumo preferente
    producto.setConsumoPreferente(
        LocalDate.of(2027, 12, 15)
    );

    boolean resultado = dao.actualizar(producto);

    if (resultado) {
        System.out.println("Producto actualizado correctamente");
    } else {
        System.out.println("No se pudo actualizar el producto");
    }

         ProductoDAO dao = new ProductoDAO();

    // Indicar el ID del producto que queremos eliminar
    int id = 2;

    // Ejecutar el método eliminar
    boolean resultado = dao.eliminar(id);

    // Mostrar el resultado
    if (resultado) {
        System.out.println("Producto eliminado correctamente");
    } else {
        System.out.println("No se pudo eliminar el producto");
    }

   MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();  
        
        System.out.println("hola: ");
 
        MenuProductos menuProductos = new MenuProductos(new Scanner(System.in));
        menuProductos.buscar();

       */

   MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();
                
                
        
    }
}

