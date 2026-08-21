package mod4.model;

import java.util.ArrayList;

public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {

        if (producto.getPrecio() < 0) {
            System.out.println("Error: el precio no puede ser negativo.");
            return;
        }

        if (producto.getCantidad() < 0) {
            System.out.println("Error: la cantidad no puede ser negativa.");
            return;
        }

        productos.add(producto);
    }

    public void mostrarProductos() {
        for (Producto producto : productos) {
            producto.mostrarInfo();
        }
    }

    public Producto productoMayorCantidad() {

        if (productos.isEmpty()) {
            return null;
        }

        Producto mayor = productos.get(0);

        for (Producto producto : productos) {
            if (producto.getCantidad() > mayor.getCantidad()) {
                mayor = producto;
            }
        }

        return mayor;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }
}
