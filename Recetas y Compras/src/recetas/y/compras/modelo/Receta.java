/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author hmyme
 */
public class Receta {
    
    private int id;
    private String nombre;
    private int raciones;
    private List<Ingrediente> ingredientes = new ArrayList< >();
    
    //CONSTRUCTOR
    
    public Receta(String nombre, int raciones){
        
        
        this.setNombre(nombre);
        this.setRaciones(raciones);
          
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.trim().isEmpty()) {
            
            throw new IllegalArgumentException("Nombre no puede estar vacio");
        }
        
        this.nombre = nombre;
    }

    public int getRaciones() {
        return raciones;
    }

    public void setRaciones(int raciones) {
        
        if (raciones <1){
            
            throw new IllegalArgumentException("Raciones no puede ser menor a 1");
        }
        
        this.raciones = raciones;
    }

    public List<Ingrediente> getIngredientes() {
        return ingredientes;
    }
    
   public void agregarIngrediente(Ingrediente ingrediente){
       
      if( ingrediente == null){
          
          throw new IllegalArgumentException(" ingrediente no puede estar vacio");
      } 
       this.ingredientes.add(ingrediente);
   }
    
    @Override
    public String toString(){
      return "id: "+ id + " nombre: " + nombre + " raciones: " + raciones + " Numero de ingredientes: " + ingredientes.size();  
        
    }






    
    






    
}
