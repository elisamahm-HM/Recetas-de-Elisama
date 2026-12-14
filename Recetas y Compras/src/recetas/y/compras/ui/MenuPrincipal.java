/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.ui;

import recetas.y.compras.modelo.Ingrediente;
import recetas.y.compras.modelo.Receta;
import recetas.y.compras.persistencia.RecetaDAO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;
import java.util.List;
import recetas.y.compras.modelo.Perecedero;
import recetas.y.compras.modelo.Producto;
import recetas.y.compras.persistencia.ProductoDAO;
import java.util.Scanner;

/**
 *
 * @author hmyme
 */
public class MenuPrincipal {

    private final Scanner sc = new Scanner(System.in);

    public void iniciar() {

        int opcion = -1;

        do {
            System.out.println("---Bienvenido a tu despensa--- ");

            System.out.println("1. Despensa");
            System.out.println("2. Recetas");
            System.out.println("3. Qué caduca pronto");
            System.out.println("4. Qué puedo cocinar");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        MenuProductos menuProductos = new MenuProductos(sc);
                        menuProductos.abrir();

                        break;

                    case 2:
                        MenuRecetas menuRecetas = new MenuRecetas();
                        menuRecetas.iniciar();
                        break;

                    case 3:
                        queCaducaPronto();
                        break;

                    case 4:
                        quePuedoCocinar();
                        break;

                    case 0:
                        System.out.println("¡Hasta pronto!");
                        break;

                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un número. Inténtalo de nuevo.");
                opcion = -1;
            }

        } while (opcion != 0);

    }

    private void queCaducaPronto() {

        System.out.println("\n--- QUÉ CADUCA PRONTO ---");

        int dias;

        try {

            System.out.print("¿Cuántos días deseas consultar? ");
            dias = Integer.parseInt(sc.nextLine());

            if (dias < 0) {
                System.out.println("Introduce un número de días válido.");
                return;
            }

        } catch (NumberFormatException e) {

            System.out.println("Debes introducir un número.");
            return;
        }

        ProductoDAO dao = new ProductoDAO();

        List<Producto> productos = dao.buscar(dias);

        if (productos.isEmpty()) {

            System.out.println("No hay productos que caduquen en ese plazo.");
            return;
        }

        System.out.println("\n--- RESULTADOS ---");

        for (Producto producto : productos) {

            if (producto instanceof Perecedero) {

                Perecedero perecedero = (Perecedero) producto;

                System.out.println("\nProducto: " + perecedero.getNombre());
                System.out.println("Cantidad: " + perecedero.getCantidad());
                System.out.println("Fecha de caducidad: " + perecedero.getFechaCaducidad());

                if (perecedero.estaCaducado()) {

                    System.out.println("Estado: ¡YA CADUCADO!");

                } else if (perecedero.getFechaCaducidad().isEqual(LocalDate.now())) {

                    System.out.println("Estado: ¡CADUCA HOY!");

                } else {

                    System.out.println("Estado: CADUCA PRONTO");
                    System.out.println("Días restantes: " + perecedero.diasParaCaducar());
                }
            }
        }

    }

    public void quePuedoCocinar() {

        System.out.println("\n--- ¿QUÉ PUEDO COCINAR? ---");

        RecetaDAO dao = new RecetaDAO();
        List<Receta> recetas = dao.listarTodos();

        ProductoDAO productoDAO = new ProductoDAO();
        List<Producto> productos = productoDAO.listarTodos();
        if (recetas.isEmpty()) {
            System.out.println("No tienes recetas registradas.");
            return;
        }
        for (Receta receta : recetas) {

            System.out.println("\nReceta: " + receta.getNombre());

            boolean sePuedePreparar = true;

            for (Ingrediente ingrediente : receta.getIngredientes()) {

                System.out.println("Ingrediente necesario: " + ingrediente.getNombre());

                boolean encontrado = false;
                
                                for (Producto producto : productos) {

                    if (producto.getNombre().equalsIgnoreCase(ingrediente.getNombre())) {

                        encontrado = true;

                        if (producto.getCantidad() >= ingrediente.getCantidad()) {
                            System.out.println("  Cantidad suficiente.");
                        } else {
                            System.out.println("  Cantidad insuficiente. Necesitas: "
                                    + (ingrediente.getCantidad() - producto.getCantidad())
                                    + " " + ingrediente.getUnidad());

                            sePuedePreparar = false;
                        }

                        break;
                    }

                }
                if (!encontrado) {
                    System.out.println("  Falta en la despensa.");

                    sePuedePreparar = false;
                }
            }
            
            if (sePuedePreparar) {
                    System.out.println("RESULTADO: ¡Puedes preparar esta receta!");
                } else {
                    System.out.println("RESULTADO: Necesitas comprar ingredientes.");
                }


        }
    }

}
