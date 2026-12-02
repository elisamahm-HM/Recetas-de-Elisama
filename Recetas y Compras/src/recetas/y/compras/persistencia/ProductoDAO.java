/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.persistencia;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import recetas.y.compras.modelo.NoPerecedero;
import recetas.y.compras.modelo.Perecedero;
import recetas.y.compras.modelo.Producto;

/**
 *
 * @author hmyme
 */
public class ProductoDAO {

    public void insertar(Producto producto) throws ClassNotFoundException {

        String SQL = "INSERT INTO producto(nombre, tipo, cantidad, unidad, categoria, fecha_de_caducidad, consumo_preferente) VALUES (?,?,?,?,?,?,?)";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);
            comandoSQL.setString(1, producto.getNombre());
            comandoSQL.setString(2, producto.getTipo());
            comandoSQL.setDouble(3, producto.getCantidad());
            comandoSQL.setString(4, producto.getUnidad());
            comandoSQL.setString(5, producto.getCategoria());

            if (producto instanceof Perecedero) {

                Perecedero per = (Perecedero) producto;
                comandoSQL.setDate(6, Date.valueOf(per.getFechaCaducidad()));
                comandoSQL.setNull(7, Types.DATE);
            } else {

                NoPerecedero np = (NoPerecedero) producto;
                comandoSQL.setNull(6, Types.DATE);
                comandoSQL.setDate(7, Date.valueOf(np.getConsumoPreferente()));

            }

            comandoSQL.execute();

            ResultSet rs = comandoSQL.getGeneratedKeys();

            if (rs.next()) {

                producto.setId(rs.getInt(1));

            }

        } catch (SQLException e) {

            System.out.println("Error al insertar: " + e.getMessage());
        }

    }

    public List<Producto> listarTodos() {

        String SQL = "SELECT * FROM Producto";
        List<Producto> productos = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexionBD = ConexionBD.conectar();
            Statement statement = conexionBD.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet resultado = statement.executeQuery(SQL);
            resultado.beforeFirst();

            while (resultado.next()) {

                Producto p;
                String tipo = resultado.getString("tipo");
                String nombre = resultado.getString("nombre");
                double cantidad = resultado.getDouble("cantidad");
                String unidad = resultado.getString("unidad");
                String categoria = resultado.getString("categoria");

                if (Perecedero.TIPO.equals(tipo)) {

                    LocalDate FechaCaducidad = resultado.getDate("FechaCaducidad").toLocalDate();

                    p = new Perecedero(nombre, cantidad, unidad, categoria, FechaCaducidad);

                } else {

                    LocalDate consumoPreferente = resultado.getDate("consumoPreferente").toLocalDate();
                    
                    p = new NoPerecedero(nombre, cantidad, unidad, categoria, consumoPreferente);
                }
                p.setId(resultado.getInt("id"));
                productos.add(p);
            }

        } catch (Exception e) {
            System.out.println(" se ha producido un fallo en el proceso de listar: " + e.getMessage());
        }
        
        return productos;
        
    }

     public Producto buscarPorId(int id){
         
         String SQL = "SELECT * FROM Producto WHERE id = ?";
         
         try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);
            comandoSQL.setInt(1, id);
            ResultSet resultado = comandoSQL.executeQuery();
            
            if(resultado.next()){
                
                Producto p;
            String tipo = resultado.getString("tipo");
            String nombre = resultado.getString("nombre");
            double cantidad = resultado.getDouble("cantidad");
            String unidad = resultado.getString("unidad");
            String categoria = resultado.getString("categoria");
             
            if(Perecedero.TIPO.equals(tipo)){
                
                LocalDate FechaCaducidad = resultado.getDate("FechaCaducidad").toLocalDate();

                p = new Perecedero(nombre, cantidad, unidad, categoria, FechaCaducidad);
                
                
            }else {
                
                 LocalDate consumoPreferente = resultado.getDate("consumoPreferente").toLocalDate();
                    
                    p = new NoPerecedero(nombre, cantidad, unidad, categoria, consumoPreferente);
                }
                p.setId(resultado.getInt("id"));
                
                
                return p;
            }
             
             
         } catch (SQLException e) {
             System.out.println(" se ha producido un fallo en el proceso de buscarPorId: "+e.getMessage());
         }
        return null;
     }
    
    
}
