package co.edu.uniquindio.factory;

import co.edu.uniquindio.model.Producto;

public class ProductoFactory {
    
    public static Producto crearProducto(String sku, String nombre, double precio) {
        if (sku == null || sku.trim().isEmpty()) {
            System.err.println("Error: El SKU no puede estar vacio");
            return null;
        }
        
        if (nombre == null || nombre.trim().isEmpty()) {
            System.err.println("Error: El nombre no puede estar vacio");
            return null;
        }
        
        if (precio < 0) {
            System.err.println("Error: El precio no puede ser negativo");
            return null;
        }
        
        return new Producto(sku.trim(), nombre.trim(), precio);
    }
    
    public static Producto crearProductoTecnologico(String tipo, String nombre, double precio) {
        String sku = generarSKUTecnologico(tipo);
        return crearProducto(sku, nombre, precio);
    }
    
    private static String generarSKUTecnologico(String tipo) {
        int numero = (int) (Math.random() * 900) + 100;
        return tipo.toUpperCase() + "-" + numero;
    }
    
    public static Producto[] crearProductosComunes() {
        Producto[] productosComunes = {
            crearProducto("TEC-001", "Teclado Mecanico RGB", 89.99),
            crearProducto("MON-002", "Monitor 24 pulgadas", 199.99),
            crearProducto("MOU-003", "Mouse Inalambrico", 29.99),
            crearProducto("AUD-004", "Audifonos Gaming", 79.99),
            crearProducto("CPU-005", "Procesador Intel i7", 299.99),
            crearProducto("RAM-006", "Memoria RAM 16GB", 89.99)
        };
        return productosComunes;
    }
    
    public static boolean esProductoValido(Producto producto) {
        return producto != null && 
               producto.getSku() != null && 
               !producto.getSku().trim().isEmpty() &&
               producto.getNombre() != null && 
               !producto.getNombre().trim().isEmpty() &&
               producto.getPrecio() >= 0;
    }
}
