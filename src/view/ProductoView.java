package view;

import model.Producto;

public class ProductoView {
    public void mostrarEncabezado(Producto p) {
        System.out.println("Producto: " + p.getNombre());
        System.out.println("   Precio base: $" + p.getPrecioBase());
    }

    public void mostrarPrecio(String descripcion, double precio) {
        System.out.println("   " + descripcion + ": $" + precio);
    }
}

