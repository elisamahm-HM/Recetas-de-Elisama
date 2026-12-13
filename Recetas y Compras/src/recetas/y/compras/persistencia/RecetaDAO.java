/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.persistencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import recetas.y.compras.modelo.Ingrediente;
import recetas.y.compras.modelo.Receta;

/**
 *
 * @author hmyme
 */
public class RecetaDAO {
    
    public void insertar(Receta r){
        
      String recetaSQL = "INSERT INTO receta(nombre, tipo, raciones) VALUES (?,?,?)";
        try {
            
            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(recetaSQL, Statement.RETURN_GENERATED_KEYS);
            comandoSQL.setString(1, r.getNombre());
            comandoSQL.setString(2, r.getTipo());
            comandoSQL.setInt(3, r.getRaciones());
          
            comandoSQL.execute(); 
           ResultSet resultado = comandoSQL.getGeneratedKeys();
          
           if(resultado.next()){
              r.setId(resultado.getInt(1));
              
               
           } 
            conexionBD.close();
            
        } catch (SQLException e) {
            
            System.out.println("Error al insertar receta "+ e.getMessage());
        }
      
        String ingredienteSQL = "INSERT INTO receta_ingrediente(id_receta, nombre, cantidad, unidad) VALUES(?,?,?,?) ";
        
        try {
          
          Connection conexionBD = ConexionBD.conectar();
          PreparedStatement comandoSQL = conexionBD.prepareStatement(ingredienteSQL);
          
          for(Ingrediente ing: r.getIngredientes()){
              
           comandoSQL.setInt(1, r.getId());
           comandoSQL.setString(2, ing.getNombre());
           comandoSQL.setDouble(3, ing.getCantidad());
           comandoSQL.setString(4, ing.getUnidad());
           
           comandoSQL.execute();
           
          }
            
            conexionBD.close();
        } catch (SQLException e) {
            
            System.out.println("Error al insertar ingrediente "+ e.getMessage());
        }
        
        
            
        }
    
    public List<Receta> listarTodos() {
        
        String SQL =" SELECT * FROM Receta";
        
        List<Receta> recetas = new ArrayList<>();
        
        try {
            
            
            Connection conexionBD = ConexionBD.conectar();
            Statement statement = conexionBD.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet resultado = statement.executeQuery(SQL);
            resultado.beforeFirst();
            
             while (resultado.next()) {
                 
                 
                 String nombre = resultado.getString("nombre");
                 String tipo = resultado.getString("tipo");// esto es segun el momento del dia
                 int raciones = resultado.getInt("raciones");
              
                 Receta r = new Receta(nombre, tipo, raciones);
                 
                 r.setId(resultado.getInt("id"));
                 recetas.add(r);
                 
                 
             }
            
             String SQL2 = "SELECT * FROM receta_ingrediente WHERE id_receta = ?";
           
             for(Receta r: recetas){
           PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL2);
           
           comandoSQL.setInt(1,r.getId());
           
           ResultSet resultado2 = comandoSQL.executeQuery(SQL2);
           
           while(resultado2.next()){
               
               String nombre = resultado2.getString("nombre");
               double cantidad = resultado2.getDouble("cantidad");
               String unidad = resultado2.getString("unidad");
               String categoria = resultado2.getString("categoria");
               
               r.setId(resultado2.getInt("id"));
               Ingrediente ing = new Ingrediente(nombre, cantidad, unidad, categoria);
               
               r.agregarIngrediente(ing);
           }
            
        } 
             conexionBD.close();
        } 
           catch (SQLException e) {
               System.out.println("Error al listar todo "+ e.getMessage());
            
        }
        
        return recetas;
        
   
        
        
    }
     public boolean actualizar(Receta r){
         
         String SQL = "UPDATE receta SET nombre  = ?, tipo = ?, raciones = ? WHERE id = ?";
         boolean actualizado = false;
         
         try {
             
            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);
            
            comandoSQL.setString(1, r.getNombre());
            comandoSQL.setString(2, r.getTipo());
            comandoSQL.setInt(3, r.getRaciones());
            comandoSQL.setInt(4, r.getId());
            
            actualizado = comandoSQL.executeUpdate()>0;
            
            if(actualizado){
                
               String SQLBorrar = "DELETE FROM receta_ingrediente WHERE id_receta = ?";
               
               PreparedStatement comandoBorrar = conexionBD.prepareStatement(SQLBorrar);
               
               comandoBorrar.setInt(1, r.getId());
               comandoBorrar.executeUpdate();
               
              String ingredienteSQL = "INSERT INTO receta_ingrediente(id_receta, nombre, cantidad, unidad) VALUES(?,?,?,?) ";
              
              PreparedStatement comandoInsertar = conexionBD.prepareStatement(ingredienteSQL);
          
          for(Ingrediente ing: r.getIngredientes()){
              
           comandoInsertar.setInt(1, r.getId());
           comandoInsertar.setString(2, ing.getNombre());
           comandoInsertar.setDouble(3, ing.getCantidad());
           comandoInsertar.setString(4, ing.getUnidad());
           
           comandoInsertar.executeUpdate();
           
          }
               
              
                       
            }
            conexionBD.close();
            
            
         } catch (SQLException e) {
             System.out.println("NO se actualizo la lista "+e.getMessage());
         }
         
         return actualizado;
     }
     
      public boolean eliminar (int id){
     
     String SQL = "DELETE FROM receta WHERE id = ? ";
        boolean eliminado = false;
        
          try {
              Connection conexionBD = ConexionBD.conectar();
              PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);
              
            comandoSQL.setInt(1, id);
            eliminado = comandoSQL.executeUpdate()>0;
            conexionBD.close();
              
              
          } catch (SQLException e) {
              System.out.println("No se ha eliminado la receta "+e.getMessage());
          }
          
          return eliminado;
          } 
      
      
        
        
}




