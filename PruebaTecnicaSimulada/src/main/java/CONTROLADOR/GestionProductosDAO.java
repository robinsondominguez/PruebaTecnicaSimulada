package CONTROLADOR;

import MODELO.Producto;
import java.util.ArrayList;
import java.util.List;

public class GestionProductosDAO implements GestionProductos {

    private final List<Producto> inventario = new ArrayList<>();
    
    @Override
    public void registrarProducto(int id, String nombre, double precio, int cantidadStock) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        if (cantidadStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        if (buscarProductoPorId(id) != null) {
            throw new IllegalArgumentException("Ya existe un producto con el ID: " + id);
        }

        inventario.add(new Producto(id, nombre.trim(), precio, cantidadStock));
    }


    @Override
    public List<Producto> listarProductos() {
        return new ArrayList<>(inventario);
    }

    @Override
    public Producto buscarProductoPorId(int id) {
        for (Producto p : inventario) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }


    @Override
    public boolean actualizarPrecio(int id, double nuevoPrecio) {
        if (nuevoPrecio <= 0) {
            throw new IllegalArgumentException("El nuevo precio debe ser mayor que cero.");
        }
        Producto producto = buscarProductoPorId(id);
        if (producto == null) {
            return false;
        }
        producto.setPrecio(nuevoPrecio);
        return true;
    }

    @Override
    public boolean actualizarStock(int id, int nuevoStock) {
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        Producto producto = buscarProductoPorId(id);
        if (producto == null) {
            return false;
        }
        producto.setCantidadStock(nuevoStock);
        return true;
    }
 
    @Override
    public boolean eliminarProducto(int id) {
        Producto producto = buscarProductoPorId(id);
        if (producto == null) {
            return false;
        }
        inventario.remove(producto);
        return true;
    }
}