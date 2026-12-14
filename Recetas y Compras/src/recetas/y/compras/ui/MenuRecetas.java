/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.ui;

import java.util.List;
import java.util.Scanner;
import recetas.y.compras.modelo.Ingrediente;
import recetas.y.compras.modelo.Receta;
import recetas.y.compras.persistencia.RecetaDAO;

/**
 *
 * @author hmyme
 */
public class MenuRecetas {

    private final Scanner sc = new Scanner(System.in);

    public void iniciar() {

        int opcion = -1;

        do {
            System.out.println("\n--- MENU DE RECETAS ---");
            System.out.println("1. Listar recetas");
            System.out.println("2. Añadir receta");
            System.out.println("3. Modificar receta");
            System.out.println("4. Eliminar receta");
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
                        modificar();
                        break;

                    case 4:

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

        System.out.println("\n--- LISTADO DE RECETAS ---");

        RecetaDAO dao = new RecetaDAO();

        List<Receta> recetas = dao.listarTodos();

        if (recetas.isEmpty()) {
            System.out.println("No hay recetas registradas.");
            return;
        }

        for (Receta receta : recetas) {

            System.out.println("\n" + receta);

            System.out.println("Ingredientes:");

            for (Ingrediente ingrediente : receta.getIngredientes()) {

                System.out.println("  - " + ingrediente);
            }
        }
    }

    private String seleccionarTipo() {

        System.out.println("\n--- TIPO DE RECETA ---");
        System.out.println("1. Desayuno");
        System.out.println("2. Merienda");
        System.out.println("3. Comida");
        System.out.println("4. Cena");
        System.out.print("Selecciona el tipo de receta: ");

        int opcion = Integer.parseInt(sc.nextLine());

        switch (opcion) {

            case 1:
                return "Desayuno";

            case 2:
                return "Merienda";

            case 3:
                return "Comida";

            case 4:
                return "Cena";

            default:
                return null;
        }
    }

    public void anadir() {

        System.out.println("\n--- AÑADIR RECETA ---");

        System.out.print("Introduce el nombre de la receta: ");
        String nombre = sc.nextLine();

        String tipo = seleccionarTipo();

        if (tipo == null) {
            System.out.println("Tipo de receta no válido. No se guardó la receta.");
            return;
        }

        System.out.print("Introduce el número de raciones: ");
        int raciones = Integer.parseInt(sc.nextLine());

        Receta receta = new Receta(nombre, tipo, raciones);

        System.out.println("\n--- AÑADIR INGREDIENTES ---");
        System.out.println("Deja el nombre vacío para terminar.");

        String nombreIngrediente;

        do {

            System.out.print("\nNombre del ingrediente (vacío para terminar): ");
            nombreIngrediente = sc.nextLine();

            if (nombreIngrediente.trim().isEmpty()) {
                break;
            }

            System.out.print("Cantidad: ");
            double cantidad = Double.parseDouble(sc.nextLine());

            System.out.print("Unidad (g, kg, ml, litros, uds...): ");
            String unidad = sc.nextLine();

            System.out.print("Categoría: ");
            String categoria = sc.nextLine();

            Ingrediente ingrediente = new Ingrediente(
                    nombreIngrediente,
                    cantidad,
                    unidad,
                    categoria
            );

            receta.agregarIngrediente(ingrediente);

            System.out.println("Ingrediente añadido correctamente.");

        } while (true);

        if (receta.getIngredientes().isEmpty()) {
            System.out.println("No se añadió ningún ingrediente. La receta no se guardó.");
            return;
        }

        RecetaDAO dao = new RecetaDAO();
        dao.insertar(receta);

        System.out.println("Receta añadida correctamente.");
    }

    public void modificar() {

        System.out.println("\n--- MODIFICAR RECETA ---");

        RecetaDAO dao = new RecetaDAO();

        List<Receta> recetas = dao.listarTodos();

        if (recetas.isEmpty()) {
            System.out.println("No hay recetas registradas.");
            return;
        }

        // Mostrar las recetas disponibles
        for (Receta receta : recetas) {
            System.out.println(receta);
        }

        System.out.print("\nIntroduce el ID de la receta que deseas modificar: ");
        int id = Integer.parseInt(sc.nextLine());

        Receta recetaSeleccionada = null;

        // Buscar la receta por su ID
        for (Receta receta : recetas) {

            if (receta.getId() == id) {
                recetaSeleccionada = receta;
                break;
            }
        }

        if (recetaSeleccionada == null) {
            System.out.println("No existe una receta con ese ID.");
            return;
        }

        System.out.println("Receta encontrada: " + recetaSeleccionada);

        // Modificar nombre
        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();

        if (!nombre.trim().isEmpty()) {
            recetaSeleccionada.setNombre(nombre);
        }

// Modificar tipo
        System.out.println("¿Deseas cambiar el tipo? (s/n): ");
        String respuesta = sc.nextLine();

        if (respuesta.equalsIgnoreCase("s")) {

            String tipo = seleccionarTipo();

            if (tipo != null) {
                recetaSeleccionada.setTipo(tipo);
            }
        }

// Modificar raciones
        System.out.print("Nuevo número de raciones: ");
        String racionesTexto = sc.nextLine();

        if (!racionesTexto.trim().isEmpty()) {
            int raciones = Integer.parseInt(racionesTexto);
            recetaSeleccionada.setRaciones(raciones);
        }
        System.out.print("¿Deseas volver a escribir los ingredientes? (s/n): ");
        String respuestaIngredientes = sc.nextLine();

        boolean cambiarIngredientes = respuestaIngredientes.equalsIgnoreCase("s");

        if (cambiarIngredientes) {

            recetaSeleccionada.getIngredientes().clear();

            System.out.println("\n--- AÑADIR NUEVOS INGREDIENTES ---");
            System.out.println("Deja el nombre vacío para terminar.");

            String nombreIngrediente;

            do {

                System.out.print("\nNombre del ingrediente: ");
                nombreIngrediente = sc.nextLine();

                if (nombreIngrediente.trim().isEmpty()) {
                    break;
                }

                System.out.print("Cantidad: ");
                double cantidad = Double.parseDouble(sc.nextLine());

                System.out.print("Unidad: ");
                String unidad = sc.nextLine();

                System.out.print("Categoría: ");
                String categoria = sc.nextLine();

                Ingrediente ingrediente = new Ingrediente(
                        nombreIngrediente,
                        cantidad,
                        unidad,
                        categoria
                );

                recetaSeleccionada.agregarIngrediente(ingrediente);

                System.out.println("Ingrediente añadido.");

            } while (true);

            if (recetaSeleccionada.getIngredientes().isEmpty()) {
                System.out.println("Debes introducir al menos un ingrediente.");
                return;
            }
        }

        boolean actualizado = dao.actualizar(recetaSeleccionada, cambiarIngredientes);

        if (actualizado) {
            System.out.println("Receta modificada correctamente.");
        } else {
            System.out.println("No se pudo modificar la receta.");
        }
    }
    public void eliminar() {

    System.out.println("\n--- ELIMINAR RECETA ---");

    RecetaDAO dao = new RecetaDAO();

    List<Receta> recetas = dao.listarTodos();

    if (recetas.isEmpty()) {
        System.out.println("No hay recetas registradas.");
        return;
    }

    // Mostrar recetas disponibles
    for (Receta receta : recetas) {
        System.out.println(receta);
    }

    System.out.print("\nIntroduce el ID de la receta que deseas eliminar: ");
    int id = Integer.parseInt(sc.nextLine());

    // Eliminar receta
    boolean eliminado = dao.eliminar(id);

    if (eliminado) {
        System.out.println("Receta eliminada correctamente.");
    } else {
        System.out.println("No existe una receta con ese ID.");
    }
}
    
}
