/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.modelo;

/**
 *
 * @author hmyme
 */
public abstract class Producto {
    
    private int id;
    private String nombre;
    private double cantidad;
    private String unidad;
    private String categoria;
    
    
   // CONTRUCTOR 
    protected Producto(String nombre, double cantidad, String unidad, String categoria){
        
        this.setNombre(nombre);
        this.setCantidad(cantidad);
        this.setUnidad(unidad);
        this.setCategoria(categoria);
        
        
        
        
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

    public abstract String getTipo();
       
    public abstract boolean estaDisponible();
    
    public abstract String ToLineaExportar();

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        
        if (cantidad <0){
            throw new IllegalArgumentException("Cantidad no puede ser menor a 0");
            
        }
        this.cantidad = cantidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        if (nombre == null || unidad.trim().isEmpty()){
            
         throw new IllegalArgumentException(" Unidad no puede estar vacio");   
        }
        
        this.unidad = unidad;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()){
       
            throw new IllegalArgumentException(" Categoria no puede estar vacio"); 
            
        }
        
        this.categoria = categoria;
    }
    
    protected String datosComunes(){
        
       return id + ";" + getTipo() + ";" + nombre + ";" + cantidad + ";" + unidad + ";" + categoria;
       
    }
    
    public void consumir (double cantidadConsumida){
        
        if (cantidadConsumida <=0 || cantidadConsumida > cantidad ){
            
            throw new IllegalArgumentException(" Cantidad Consumida no valida");
            
                
            
            
        }
        
        this.cantidad = this.cantidad - cantidadConsumida;
        
        
    }
    @Override
    public String toString(){
        return id + " " + nombre + " " + cantidad + " " + unidad + " " + categoria + " " + getTipo();
        
    }
    
    
}
