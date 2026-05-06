package CONTROLADOR;

import MODELO.Producto;
import java.util.List;

public interface GestionProductos {

    void registrarProducto(int id, String nombre, double precio, int cantidadStock);

    List<Producto> listarProductos();

    Producto buscarProductoPorId(int id);

    boolean actualizarPrecio(int id, double nuevoPrecio);

    boolean actualizarStock(int id, int nuevoStock);

    boolean eliminarProducto(int id);
}
