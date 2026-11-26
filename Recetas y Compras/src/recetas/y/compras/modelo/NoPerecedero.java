/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.modelo;

import java.time.LocalDate;

/**
 *
 * @author hmyme
 */
public class NoPerecedero extends Producto{
   public static final String TIPO = "NO PERECEDERO";
    private LocalDate consumoPreferente;
    
    //CONSTRUCTOR
    public NoPerecedero(String nombre, double cantidad,String unidad,String categoria,LocalDate consumoPreferente){
        super(nombre,cantidad,unidad,categoria);
        this.consumoPreferente = consumoPreferente;
        
        
    }

    public LocalDate getConsumoPreferente() {
        return consumoPreferente;
    }

    public void setConsumoPreferente(LocalDate consumoPreferente) {
        this.consumoPreferente = consumoPreferente;
    }
    
    
    
    

    @Override
    public String getTipo() {
      return TIPO;
    }

    @Override
    public boolean estaDisponible() {
        
        if(getCantidad()>0){
            
            return true;
        }
        
        return false;
    }
    
    public String ToLineaExportar(){
        
        return datosComunes()+";;"+ (consumoPreferente == null? "" : consumoPreferente)+";";
        
    }
    @Override
    public String toString(){
        
        return super.toString()+" consumir antes del: "+ consumoPreferente;
    }
    
    
}
