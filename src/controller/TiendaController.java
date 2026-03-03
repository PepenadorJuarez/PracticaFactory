package controller;

import model.Producto;
import model.DescuentoPorcentaje;
import model.DescuentoFijo;
import model.DescuentoTemporada;
import model.SinDescuento;
import view.ProductoView;

public class TiendaController {
    private ProductoView view;

    public TiendaController() {
        this.view = new ProductoView();
    }

    public void ejecutarDemo() {
        Producto laptop = new Producto("Laptop Gamer", 1500.00);
        Producto camisa = new Producto("Camisa de Algodón", 50.00);

        // Laptop
        view.mostrarEncabezado(laptop);
        laptop.setEstrategiaDescuento(new DescuentoPorcentaje(20));
        view.mostrarPrecio("Con descuento del 20%", laptop.calcularPrecioFinal());

        laptop.setEstrategiaDescuento(new DescuentoFijo(200));
        view.mostrarPrecio("Con descuento fijo de $200", laptop.calcularPrecioFinal());

        laptop.setEstrategiaDescuento(new SinDescuento());
        view.mostrarPrecio("Sin descuento", laptop.calcularPrecioFinal());

        System.out.println();

        // Camisa
        view.mostrarEncabezado(camisa);
        camisa.setEstrategiaDescuento(new DescuentoTemporada());
        view.mostrarPrecio("Con descuento de temporada", camisa.calcularPrecioFinal());
    }
}

