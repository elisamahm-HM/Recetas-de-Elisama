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

                if (np.getConsumoPreferente() != null) {
                    comandoSQL.setDate(7, Date.valueOf(np.getConsumoPreferente()));
                } else {
                    comandoSQL.setNull(7, Types.DATE);
                }

            }

            comandoSQL.execute();

            ResultSet rs = comandoSQL.getGeneratedKeys();

            if (rs.next()) {

                producto.setId(rs.getInt(1));

            }
            conexionBD.close();
        } catch (SQLException e) {

            System.out.println("Error al insertar: " + e.getMessage());
        }

    }

    public List<Producto> listarTodos() {

        String SQL = "SELECT * FROM Producto";
        List<Producto> productos = new ArrayList<>();

        try {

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

                    Date fechaSQL = resultado.getDate("fecha_de_caducidad");

                    LocalDate fechaCaducidad = (fechaSQL != null)
                            ? fechaSQL.toLocalDate() : null;

                    p = new Perecedero(nombre, cantidad, unidad, categoria, fechaCaducidad);

                } else {

                    Date fechaSQL = resultado.getDate("consumo_preferente");

                    LocalDate consumoPreferente = (fechaSQL != null)
                            ? fechaSQL.toLocalDate() : null;

                    p = new NoPerecedero(nombre, cantidad, unidad, categoria, consumoPreferente);
                }
                p.setId(resultado.getInt("id"));
                productos.add(p);
            }
            conexionBD.close();
        } catch (SQLException e) {
            System.out.println(" se ha producido un fallo en el proceso de listar: " + e.getMessage());
        }

        return productos;

    }

    public Producto buscarPorId(int id) {

        String SQL = "SELECT * FROM Producto WHERE id = ?";

        try {

            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);
            comandoSQL.setInt(1, id);
            ResultSet resultado = comandoSQL.executeQuery();

            if (resultado.next()) {

                Producto p;
                String tipo = resultado.getString("tipo");
                String nombre = resultado.getString("nombre");
                double cantidad = resultado.getDouble("cantidad");
                String unidad = resultado.getString("unidad");
                String categoria = resultado.getString("categoria");

                if (Perecedero.TIPO.equals(tipo)) {

                    Date fechaSQL = resultado.getDate("fecha_de_caducidad");

                    LocalDate fechaCaducidad = (fechaSQL != null)
                            ? fechaSQL.toLocalDate() : null;

                    p = new Perecedero(nombre, cantidad, unidad, categoria, fechaCaducidad);

                } else {

                    Date fechaSQL = resultado.getDate("consumo_preferente");

                    LocalDate consumoPreferente = (fechaSQL != null)
                            ? fechaSQL.toLocalDate() : null;

                    p = new NoPerecedero(nombre, cantidad, unidad, categoria, consumoPreferente);
                }
                p.setId(resultado.getInt("id"));

                return p;
            }
            conexionBD.close();
        } catch (SQLException e) {
            System.out.println(" se ha producido un fallo en el proceso de buscarPorId: " + e.getMessage());
        }
        return null;
    }

    public List<Producto> buscar(int dias) {

        String SQL = "SELECT * FROM producto WHERE fecha_de_caducidad <= ? ";

        List<Producto> sinCaducar = new ArrayList<>();
        try {

            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);
            LocalDate limite = LocalDate.now().plusDays(dias);
            comandoSQL.setDate(1, Date.valueOf(limite));
            ResultSet resultado = comandoSQL.executeQuery();
            resultado.beforeFirst();

            while (resultado.next()) {

                String nombre = resultado.getString("nombre");
                double cantidad = resultado.getDouble("cantidad");
                String unidad = resultado.getString("unidad");
                String categoria = resultado.getString("categoria");

                LocalDate FechaCaducidad = resultado.getDate("fecha_de_caducidad").toLocalDate();

                Producto p = new Perecedero(nombre, cantidad, unidad, categoria, FechaCaducidad);
                p.setId(resultado.getInt("id"));
                sinCaducar.add(p);
            }
            conexionBD.close();// añadir en todos los metodos DAO
        } catch (Exception e) {

            System.out.println("Error al buscar " + e.getMessage());
        }
        return sinCaducar;
    }

    public List<Producto> buscar(String nombre) {

        String SQL = "SELECT * FROM producto WHERE LOWER(nombre) LIKE LOWER(?)";

        List<Producto> lista = new ArrayList<>();
        try {

            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);

            comandoSQL.setString(1, "%" + nombre + "%");
            ResultSet resultado = comandoSQL.executeQuery();

            while (resultado.next()) {

                Producto p;
                String tipo = resultado.getString("tipo");
                String nombreBD = resultado.getString("nombre");
                double cantidad = resultado.getDouble("cantidad");
                String unidad = resultado.getString("unidad");
                String categoria = resultado.getString("categoria");

                if (Perecedero.TIPO.equals(tipo)) {

                    LocalDate FechaCaducidad = resultado.getDate("fecha_de_caducidad").toLocalDate();

                    p = new Perecedero(nombreBD, cantidad, unidad, categoria, FechaCaducidad);

                } else {

                    Date fechaSQL = resultado.getDate("consumo_preferente");

                    LocalDate consumoPreferente = (fechaSQL != null)
                            ? fechaSQL.toLocalDate() : null;

                    p = new NoPerecedero(nombreBD, cantidad, unidad, categoria, consumoPreferente);
                }
                p.setId(resultado.getInt("id"));
                lista.add(p);
            }
            conexionBD.close();// añadir en todos los metodos DAO
        } catch (Exception e) {

            System.out.println("Error al buscar " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Producto producto) {

        String SQL = " UPDATE producto SET nombre = ?, cantidad = ?, unidad = ?, categoria = ?,fecha_de_caducidad =?,consumo_preferente =?  WHERE id = ? ";
        boolean actualizado = false;

        try {
            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);

            comandoSQL.setString(1, producto.getNombre());

            comandoSQL.setDouble(2, producto.getCantidad());
            comandoSQL.setString(3, producto.getUnidad());
            comandoSQL.setString(4, producto.getCategoria());

            if (producto instanceof Perecedero) {

                Perecedero per = (Perecedero) producto;
                comandoSQL.setDate(5, Date.valueOf(per.getFechaCaducidad()));
                comandoSQL.setNull(6, Types.DATE);
            } else {

                NoPerecedero np = (NoPerecedero) producto;
                comandoSQL.setNull(5, Types.DATE);

                if (np.getConsumoPreferente() != null) {
                    comandoSQL.setDate(6, Date.valueOf(np.getConsumoPreferente()));
                } else {
                    comandoSQL.setNull(6, Types.DATE);
                }

            }
            comandoSQL.setInt(7, producto.getId());

            actualizado = comandoSQL.executeUpdate() > 0;

            conexionBD.close();

        } catch (SQLException e) {

            System.out.println(" NO se actualizo la lista " + e.getMessage());
        }
        return actualizado;
    }

    public boolean eliminar(int id) {

        String SQL = "DELETE FROM producto WHERE id = ? ";
        boolean eliminado = false;

        try {
            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(SQL);

            comandoSQL.setInt(1, id);
            eliminado = comandoSQL.executeUpdate() > 0;
            conexionBD.close();

        } catch (SQLException e) {
            System.out.println("No se ha eliminado el producto " + e.getMessage());
        }

        return eliminado;
    }
}
