package mod4.service;

import mod4.model.Producto;
import mod4.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import mod4.exception.HttpException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

  public Producto guardar(Producto producto) {

    if (producto.getNombre() == null || producto.getNombre().isBlank()) {
        throw new HttpException("El nombre del producto es obligatorio", 400);
    }

    if (producto.getPrecio() <= 0) {
        throw new HttpException("El precio debe ser mayor que 0", 400);
    }

    if (producto.getCantidad() < 0) {
        throw new HttpException("La cantidad no puede ser negativa", 400);
    }

    return productoRepository.save(producto);
}

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
