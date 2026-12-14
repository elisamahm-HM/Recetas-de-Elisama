/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.ui;

import recetas.y.compras.persistencia.ProductoDAO;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.List;
import recetas.y.compras.modelo.Producto;
import recetas.y.compras.modelo.Perecedero;
import recetas.y.compras.modelo.NoPerecedero;
import recetas.y.compras.persistencia.ProductoDAO;

/**
 *
 * @author hmyme
 */
public class MenuProductos {

    private ProductoDAO productoDAO = new ProductoDAO();
    private final Scanner sc;

    public MenuProductos(Scanner sc) {
        this.sc = sc;
    }

    public void abrir() {

        int opcion = -1;

        do {
            System.out.println("\n--- MENU DE DESPENSA ---");
            System.out.println("1. Listar productos");
            System.out.println("2. Añadir producto");
            System.out.println("3. Buscar producto por nombre");
            System.out.println("4. Modificar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("0. Volver al menú principal");
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {

                    case 1:
                        listar();
                        break;

                    case 2:
                        anadir();
                        break;

                    case 3:
                        buscar();
                        break;

                    case 4:
                        modificar();
                        break;

                    case 5:
                        eliminar();
                        break;

                    case 0:
                        System.out.println("Volviendo al menú principal...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un número.");
                opcion = -1;
            }

        } while (opcion != 0);
    }

    public void listar() {

        ProductoDAO dao = new ProductoDAO();
        List<Producto> productos = dao.listarTodos();

        if (productos.isEmpty()) {
            System.out.println("La despensa está vacía.");
            return;
        }

        System.out.println("\n--- LISTA DE PRODUCTOS ---");

        System.out.printf("%-5s %-20s %-12s %-12s %-20s%n",
                "ID", "NOMBRE", "CANTIDAD", "UNIDAD", "FECHA");

        for (Producto producto : productos) {

            String fecha = "Sin fecha";

            if (producto instanceof Perecedero) {

                Perecedero per = (Perecedero) producto;

                if (per.getFechaCaducidad() != null) {
                    fecha = per.getFechaCaducidad().toString();
                }

            } else if (producto instanceof NoPerecedero) {

                NoPerecedero np = (NoPerecedero) producto;

                if (np.getConsumoPreferente() != null) {
                    fecha = np.getConsumoPreferente().toString();
                }
            }

            System.out.printf("%-5d %-20s %-12.2f %-12s %-20s%n",
                    producto.getId(),
                    producto.getNombre(),
                    producto.getCantidad(),
                    producto.getUnidad(),
                    fecha);
        }
    }

    public void buscar() {

        System.out.println("\n--- BUSCAR PRODUCTO ---");

        System.out.print("Introduce el nombre del producto: ");
        String nombre = sc.nextLine();

        ProductoDAO dao = new ProductoDAO();
        List<Producto> productos = dao.buscar(nombre);

        if (productos.isEmpty()) {
            System.out.println("No se encontraron productos.");
            return;
        }

        System.out.println("\n--- RESULTADOS DE LA BÚSQUEDA ---");

        for (Producto producto : productos) {

            if (producto instanceof NoPerecedero) {

                NoPerecedero np = (NoPerecedero) producto;

                if (np.getConsumoPreferente() == null) {
                    System.out.println(
                            producto.getId() + " "
                            + producto.getNombre() + " "
                            + producto.getCantidad() + " "
                            + producto.getUnidad() + " "
                            + producto.getCategoria()
                            + " NO PERECEDERO - Sin fecha"
                    );
                } else {
                    System.out.println(producto);
                }

            } else {
                System.out.println(producto);
            }
        }

    }

    public void modificar() {

        System.out.println("\n--- MODIFICAR PRODUCTO ---");
        
        listar();

        System.out.print("Introduce el ID del producto que deseas modificar: ");
        int id = Integer.parseInt(sc.nextLine());

        ProductoDAO dao = new ProductoDAO();

        Producto producto = dao.buscarPorId(id);

        if (producto == null) {
            System.out.println("No se encontró ningún producto con ese ID.");
            return;
        }

        System.out.println("\nProducto encontrado:");
        System.out.println(producto);
        System.out.println("\nIntroduce los nuevos datos:");

        System.out.print("Nuevo nombre (Enter para conservar): ");
        String nombre = sc.nextLine();

        if (nombre.trim().isEmpty()) {
            nombre = producto.getNombre();
        }

        System.out.print("Nueva cantidad (Enter para conservar): ");
        String cantidadTexto = sc.nextLine();

        double cantidad;

        if (cantidadTexto.trim().isEmpty()) {
            cantidad = producto.getCantidad();
        } else {
            cantidad = Double.parseDouble(cantidadTexto);
        }

        System.out.print("Nueva unidad (Enter para conservar): ");
        String unidad = sc.nextLine();

        if (unidad.trim().isEmpty()) {
            unidad = producto.getUnidad();
        }

        System.out.print("Nueva categoría (Enter para conservar): ");
        String categoria = sc.nextLine();

        if (categoria.trim().isEmpty()) {
            categoria = producto.getCategoria();
        }

        LocalDate fecha = null;

        if (producto instanceof Perecedero) {

            System.out.print("Nueva fecha de caducidad (AAAA-MM-DD, Enter para conservar): ");
            String fechaTexto = sc.nextLine();

            if (fechaTexto.trim().isEmpty()) {
                fecha = ((Perecedero) producto).getFechaCaducidad();
            } else {
                fecha = LocalDate.parse(fechaTexto);
            }

        } else if (producto instanceof NoPerecedero) {

            System.out.print("Nueva fecha de consumo preferente (AAAA-MM-DD, Enter para conservar): ");
            String fechaTexto = sc.nextLine();

            if (fechaTexto.trim().isEmpty()) {
                fecha = ((NoPerecedero) producto).getConsumoPreferente();
            } else {
                fecha = LocalDate.parse(fechaTexto);
            }
        }

// ACTUALIZAR LOS DATOS DEL PRODUCTO
        producto.setNombre(nombre);
        producto.setCantidad(cantidad);
        producto.setUnidad(unidad);
        producto.setCategoria(categoria);

        if (producto instanceof Perecedero) {

            ((Perecedero) producto).setFechaCaducidad(fecha);

        } else if (producto instanceof NoPerecedero) {

            ((NoPerecedero) producto).setConsumoPreferente(fecha);

        }

// GUARDAR EN LA BASE DE DATOS
        

        boolean actualizado = productoDAO.actualizar(producto);

        if (actualizado) {
            System.out.println("\n¡Producto actualizado correctamente!");
        } else {
            System.out.println("\nNo se pudo actualizar el producto.");
        }
    }

    public void anadir() {

        System.out.println("\n--- AÑADIR PRODUCTO ---");

        System.out.println("¿Qué tipo de producto deseas añadir?");
        System.out.println("1. Perecedero");
        System.out.println("2. No perecedero");
        System.out.print("Selecciona una opción: ");

        int tipo = Integer.parseInt(sc.nextLine());

        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo de producto no válido.");
            return;
        }

        // DATOS COMUNES
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad: ");
        double cantidad = Double.parseDouble(sc.nextLine());

        System.out.print("Unidad (kg, litros, unidades...): ");
        String unidad = sc.nextLine();

        System.out.print("Categoría: ");
        String categoria = sc.nextLine();
// FECHA Y CREACIÓN DEL PRODUCTO

        Producto producto;

        try {

            if (tipo == 1) {

                System.out.print("Fecha de caducidad (AAAA-MM-DD): ");
                String fechaTexto = sc.nextLine();

                LocalDate fechaCaducidad = LocalDate.parse(fechaTexto);

                producto = new Perecedero(
                        nombre, cantidad, unidad, categoria, fechaCaducidad);

            } else {

                System.out.print("Consumo preferente (AAAA-MM-DD o Enter para omitir): ");
                String fechaTexto = sc.nextLine();

                LocalDate consumoPreferente = null;

                if (!fechaTexto.trim().isEmpty()) {
                    consumoPreferente = LocalDate.parse(fechaTexto);
                }

                producto = new NoPerecedero(
                        nombre, cantidad, unidad, categoria, consumoPreferente);
            }

            ProductoDAO dao = new ProductoDAO();
            dao.insertar(producto);

            System.out.println("Producto añadido correctamente.");

        } catch (DateTimeParseException e) {
            System.out.println("Fecha no válida. Usa el formato AAAA-MM-DD.");

        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el controlador de MySQL.");
        }
    }

    public void eliminar() {

        System.out.println("\n--- ELIMINAR PRODUCTO ---");

        listar();

        System.out.print("Introduce el ID del producto que deseas eliminar: ");
        int id = Integer.parseInt(sc.nextLine());

        Producto producto = productoDAO.buscarPorId(id);

        if (producto == null) {
            System.out.println("No se encontró ningún producto con ese ID.");
            return;
        }

        System.out.println("\nProducto encontrado:");
        System.out.println(producto);

        System.out.print("¿Estás seguro de eliminarlo? (S/N): ");
        String confirmacion = sc.nextLine();

        if (confirmacion.equalsIgnoreCase("S")) {

            boolean eliminado = productoDAO.eliminar(id);

            if (eliminado) {
                System.out.println("\n¡Producto eliminado correctamente!");
            } else {
                System.out.println("\nNo se pudo eliminar el producto.");
            }

        } else {
            System.out.println("\nEliminación cancelada.");
        }
    }

}
