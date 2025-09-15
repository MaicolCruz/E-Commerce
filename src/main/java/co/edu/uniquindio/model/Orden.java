package co.edu.uniquindio.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* DECISION DE DISENO: Se usa ArrayList porque:
    1. Permite productos duplicados (mismo producto varias veces)
    2. Mantiene el orden de insercion (util para reportes)
    3. Acceso eficiente por indice O(1)
    4. Es la implementacion mas simple para este caso de uso
*/
public class Orden {
    
    private int id; 
    private List<Producto> productos;
    
    public Orden(int id) {
        this.id = id;
        this.productos = new ArrayList<>();
    }
    
    public void agregarProducto(Producto producto) {
        if (producto != null) {
            productos.add(producto);
        }
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Producto producto : productos) {
            total += producto.getPrecio();
        }
        return total;
    }

    public Set<Producto> obtenerProductosUnicos() {
        return new HashSet<>(productos);
    }

    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public List<Producto> getProductos() {
        return productos;
    }
    
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
    
    @Override
    public String toString() {
        return "Orden{" +
                "id=" + id +
                ", productos=" + productos.size() +
                ", total=" + calcularTotal() +
                '}';
    }
}
