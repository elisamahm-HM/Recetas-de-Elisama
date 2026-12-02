/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.modelo;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author hmyme
 */
public class Perecedero extends Producto{
    public static final String TIPO = "PERECEDERO";
    private LocalDate fechaCaducidad;
   
    //CONSTRUCTOR
    public Perecedero(String nombre, double cantidad, String unidad, String categoria, LocalDate FechaCaducidad){
        super(nombre, cantidad, unidad, categoria);
        this.fechaCaducidad = FechaCaducidad;
      }  
     //METODOS PROPIOS
     public boolean estaCaducado(){
         return fechaCaducidad.isBefore(LocalDate.now());
            
         
     }
     public long diasParaCaducar() {

        return ChronoUnit.DAYS.between(LocalDate.now(), fechaCaducidad);

    }
     
     public boolean caducaPronto(int dias) {
         
         if(!estaCaducado() && diasParaCaducar()<= dias){
             
             return true;
             
         } 
         return false;
         
     }
     
        @Override
        public String getTipo() {
            return TIPO;
        }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

        @Override
        public boolean estaDisponible() {
            
           if( getCantidad()>0 && !estaCaducado()) {
               
               return true;
           }
            return false;
        }
        
        public String ToLineaExportar(){
            
            return datosComunes()+";"+(fechaCaducidad == null? "" : fechaCaducidad)+";";
        }
       @Override
        public String toString(){
            
            return super.toString()+" caduca: "+fechaCaducidad;
            
        }
        
    }

  
    

