package mod4.model;

public class ProductoElectronico extends Producto {

    private String marca;

    public ProductoElectronico(String nombre, double precio, int cantidad, String marca) {
        super(nombre, precio, cantidad);
        this.marca = marca;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Producto electrónico: " + getNombre());
        System.out.println("Precio: " + getPrecio());
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Marca: " + marca);
    }
}
