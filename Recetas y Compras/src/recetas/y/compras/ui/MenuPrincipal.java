/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recetas.y.compras.ui;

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
                        MenuProductos menuProductos = new MenuProductos();
                        menuProductos.iniciar();

                        break;

                    case 2:
                        MenuRecetas menuRecetas = new MenuRecetas();
                        menuRecetas.iniciar();
                        break;

                    case 3:
                        System.out.println("Qué caduca pronto: en construcción.");
                        break;

                    case 4:
                        System.out.println("Qué puedo cocinar: en construcción.");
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
}
