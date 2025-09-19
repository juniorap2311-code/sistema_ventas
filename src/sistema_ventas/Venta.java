package sistema_ventas;

import java.util.ArrayList;

public class Venta {
    private ArrayList<Producto> carrito;
    private double total;

    public Venta() {
        carrito = new ArrayList<>();
        total = 0;
    }

    public void agregarProducto(Producto p, int cantidad) {
        if (cantidad <= p.getCantidad()) {
            carrito.add(new Producto(p.getNombre(), p.getPrecio(), cantidad));
            total += p.getPrecio() * cantidad;
            p.setCantidad(p.getCantidad() - cantidad);
            System.out.println("✅ Producto agregado al carrito.");
        } else {
            System.out.println("❌ No hay suficiente stock.");
        }
    }

    public void mostrarCarrito() {
        System.out.println("\n--- Carrito de Compras ---");
        for (Producto p : carrito) {
            System.out.println(p.getNombre() + " x" + p.getCantidad() +
                               " = S/" + (p.getPrecio() * p.getCantidad()));
        }
        System.out.println("TOTAL: S/" + total);
    }

    public double getTotal() {
        return total;
    }
}