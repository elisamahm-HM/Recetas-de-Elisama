/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.persistencia;

import java.sql.*;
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
            
            
        } catch (SQLException e) {
            
            System.out.println("Error al insertar receta "+ e.getMessage());
        }
      
        String ingredienteSQL = "INSERT INTO ingrediente(id_receta, nombre, cantidad, unidad) VALUES(?,?,?,?) ";
        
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
            
            
        } catch (SQLException e) {
            
            System.out.println("Error al insertar ingrediente "+ e.getMessage());
        }
        
    }
    
}
