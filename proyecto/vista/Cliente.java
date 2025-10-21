package co.edu.poli.proyecto.vista;

import co.edu.poli.proyecto.model.*;
import co.edu.poli.proyecto.servicios.ImplementacionCRUD;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ImplementacionCRUD servicio = new ImplementacionCRUD();
        int opcion;

        do {
            System.out.println("\n========================================");
            System.out.println("  REGISTRO DE ALIMENTOS DESHIDRATADOS");
            System.out.println("     MISIÓN ESPACIAL TRIPULADA");
            System.out.println("========================================");
            System.out.println("1. Crear Alimento");
            System.out.println("2. Listar Alimentos");
            System.out.println("3. Buscar Alimento");
            System.out.println("4. Actualizar Alimento");
            System.out.println("5. Eliminar Alimento");
            System.out.println("0. Salir");
            System.out.println("========================================");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    crearProducto(sc, servicio);
                    break;
                case 2:
                    listarProductos(servicio);
                    break;
                case 3:
                    buscarProducto(sc, servicio);
                    break;
                case 4:
                    actualizarProducto(sc, servicio);
                    break;
                case 5:
                    eliminarProducto(sc, servicio);
                    break;
                case 0:
                    System.out.println("\n¡Gracias por usar el sistema! Hasta luego.");
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void crearProducto(Scanner sc, ImplementacionCRUD servicio) {
        System.out.println("\n--- CREAR NUEVO ALIMENTO DESHIDRATADO ---");
        System.out.print("Código único: ");
        String codigo = sc.nextLine();
        System.out.print("Nombre del alimento: ");
        String nombre = sc.nextLine();
        System.out.print("Fecha de caducidad (dd/mm/yyyy): ");
        String fecha = sc.nextLine();
        System.out.print("Cantidad disponible (porciones): ");
        int cantidad = sc.nextInt();
        System.out.print("Temperatura esperada (°C): ");
        double temperatura = sc.nextDouble();
        sc.nextLine();

        AlimentoDeshidratado alimento = new AlimentoDeshidratado(codigo, nombre, fecha, cantidad, temperatura);
        String resultado = servicio.create(alimento);
        System.out.println("\n✓ " + resultado);
    }

    private static void listarProductos(ImplementacionCRUD servicio) {
        System.out.println("\n--- LISTA DE ALIMENTOS DESHIDRATADOS ---");
        Producto[] productos = servicio.read();
        if (productos.length == 0) {
            System.out.println("⚠ No hay alimentos registrados");
        } else {
            for (int i = 0; i < productos.length; i++) {
                System.out.println((i + 1) + ". " + productos[i]);
            }
        }
    }

    private static void buscarProducto(Scanner sc, ImplementacionCRUD servicio) {
        System.out.println("\n--- BUSCAR ALIMENTO ---");
        System.out.print("Ingrese el código del alimento: ");
        String codigo = sc.nextLine();
        Producto p = servicio.read(codigo);
        if (p != null) {
            System.out.println("\n✓ Alimento encontrado:");
            System.out.println(p);
        } else {
            System.out.println("\n❌ Alimento no encontrado");
        }
    }

    private static void actualizarProducto(Scanner sc, ImplementacionCRUD servicio) {
        System.out.println("\n--- ACTUALIZAR ALIMENTO ---");
        System.out.print("Código del alimento a actualizar: ");
        String codigo = sc.nextLine();
        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Nueva fecha de caducidad: ");
        String fecha = sc.nextLine();
        System.out.print("Nueva cantidad (porciones): ");
        int cantidad = sc.nextInt();
        System.out.print("Nueva temperatura esperada (°C): ");
        double temperatura = sc.nextDouble();
        sc.nextLine();

        AlimentoDeshidratado alimento = new AlimentoDeshidratado(codigo, nombre, fecha, cantidad, temperatura);
        String resultado = servicio.update(codigo, alimento);
        System.out.println("\n" + resultado);
    }

    private static void eliminarProducto(Scanner sc, ImplementacionCRUD servicio) {
        System.out.println("\n--- ELIMINAR ALIMENTO ---");
        System.out.print("Código del alimento a eliminar: ");
        String codigo = sc.nextLine();
        String resultado = servicio.delete(codigo);
        System.out.println("\n" + resultado);
    }
}