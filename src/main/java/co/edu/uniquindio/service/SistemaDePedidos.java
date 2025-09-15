package co.edu.uniquindio.service;

import co.edu.uniquindio.model.Orden;
import co.edu.uniquindio.model.Producto;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class SistemaDePedidos {
    
    /** DECISION DE DISEÑO: usamos HashMap para el catalogo porque:
    1. Busqueda por SKU en tiempo O(1) y evitamos el 0(n)
    2. SKU es unico, perfecto para usar como K/V
    3. Escalabilidad: con miles de productos sigue siendo eficiente
    */ 
    private Map<String, Producto> catalogoProductos;
    
    /** DECISION DE DISENO: usamos LinkedList implementando Queue porque:
    1. Garantiza procesamiento FIFO (First-In, First-Out)
    2. Operaciones de insercion y eliminacion en O(1)
    3. Perfecto para colas de pedidos donde el orden importa
    4. LinkedList es mas eficiente que ArrayList para operaciones en extremos
    */
    private Queue<Orden> colaDePedidos;
    
    public SistemaDePedidos() {
        this.catalogoProductos = new HashMap<>();
        this.colaDePedidos = new LinkedList<>();
    }

    public void agregarProductoAlCatalogo(Producto producto) {
        if (producto != null && producto.getSku() != null) {
            catalogoProductos.put(producto.getSku(), producto);
        }
    }

    public Producto buscarProducto(String sku) {
        return catalogoProductos.get(sku);
    }

    public void registrarOrden(Orden orden) {
        if (orden != null) {
            colaDePedidos.offer(orden); // offer es mas seguro que add
        }
    }

    public Orden procesarSiguienteOrden() {
        if (colaDePedidos.isEmpty()) {
            System.out.println("La cola de pedidos esta vacia. No hay ordenes para procesar.");
            return null;
        }
        
        Orden orden = colaDePedidos.poll();
        System.out.println("Procesando Orden #" + orden.getId() + 
                          " con un total de $" + String.format("%.2f", orden.calcularTotal()));
        return orden;
    }
    
    public static <T> void imprimirColeccion(String titulo, Collection<T> coleccion) {
        System.out.println("\n=== " + titulo + " ===");
        
        if (coleccion.isEmpty()) {
            System.out.println("No hay elementos en esta coleccion.");
            return;
        }
        
        int contador = 1;
        for (T elemento : coleccion) {
            System.out.println(contador + ". " + elemento.toString());
            contador++;
        }
        System.out.println("Total de elementos: " + coleccion.size());
    }

    public Map<String, Producto> getCatalogoProductos() {
        return catalogoProductos;
    }
    
    public Queue<Orden> getColaDePedidos() {
        return colaDePedidos;
    }
}
