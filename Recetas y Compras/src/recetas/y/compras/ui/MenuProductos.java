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
public class MenuProductos {
    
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
            System.out.println("0. Volver al menú principal");
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {

                    case 1:
                        System.out.println("Listar productos: en construcción.");
                        break;

                    case 2:
                        System.out.println("Añadir producto: en construcción.");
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
    
    
}
