package sistema_ventas;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inventario inicial
        ArrayList<Producto> inventario = new ArrayList<>();
        inventario.add(new Producto("Arroz", 4.50, 10));
        inventario.add(new Producto("Azúcar", 3.20, 15));
        inventario.add(new Producto("Leche", 5.00, 8));

        Venta venta = new Venta();

        int opcion;
        do {
            System.out.println("\n===== SISTEMA DE VENTAS =====");
            System.out.println("1. Ver productos");
            System.out.println("2. Agregar producto al carrito");
            System.out.println("3. Ver carrito");
            System.out.println("4. Finalizar compra");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Inventario ---");
                    for (int i = 0; i < inventario.size(); i++) {
                        System.out.println((i + 1) + ". " + inventario.get(i));
                    }
                    break;
                case 2:
                    System.out.print("Número del producto: ");
                    int num = sc.nextInt();
                    if (num > 0 && num <= inventario.size()) {
                        Producto p = inventario.get(num - 1);
                        System.out.print("Cantidad: ");
                        int cant = sc.nextInt();
                        venta.agregarProducto(p, cant);
                    } else {
                        System.out.println("❌ Producto no válido.");
                    }
                    break;
                case 3:
                    venta.mostrarCarrito();
                    break;
                case 4:
                    venta.mostrarCarrito();
                    System.out.println("✅ Compra finalizada. ¡Gracias!");
                    opcion = 0; // Termina el programa
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}