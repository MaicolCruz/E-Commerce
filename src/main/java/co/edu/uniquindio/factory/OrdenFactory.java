package co.edu.uniquindio.factory;

import co.edu.uniquindio.model.Orden;
import co.edu.uniquindio.model.Producto;

import java.util.ArrayList;
import java.util.List;

public class OrdenFactory {
    
    private static int contadorId = 100;
    public static Orden crearOrden() {
        contadorId++;
        return new Orden(contadorId);
    }

    public static Orden crearOrden(int id) {
        return new Orden(id);
    }
    
    public static Orden crearOrdenConProductos(List<Producto> productos) {
        Orden orden = crearOrden();
        
        if (productos != null) {
            for (Producto producto : productos) {
                if (ProductoFactory.esProductoValido(producto)) {
                    orden.agregarProducto(producto);
                }
            }
        }
        
        return orden;
    }
    
    //tipoOrden tipo de orden (BASICA, PREMIUM, GAMING)

    public static Orden crearOrdenEjemplo(String tipoOrden) {
        Orden orden = crearOrden();
        
        switch (tipoOrden.toUpperCase()) {
            case "BASICA":
                //orden uno
                orden.agregarProducto(ProductoFactory.crearProducto("TEC-001", "Teclado Basico", 29.99));
                orden.agregarProducto(ProductoFactory.crearProducto("MOU-002", "Mouse Basico", 15.99));
                break;
                
            case "PREMIUM":
                //orden dos
                orden.agregarProducto(ProductoFactory.crearProducto("TEC-001", "Teclado Mecanico RGB", 89.99));
                orden.agregarProducto(ProductoFactory.crearProducto("MON-002", "Monitor 24 pulgadas", 199.99));
                orden.agregarProducto(ProductoFactory.crearProducto("MOU-003", "Mouse Inalambrico", 29.99));
                break;
                
            case "GAMING":
                //orden tres
                orden.agregarProducto(ProductoFactory.crearProducto("TEC-001", "Teclado Gaming RGB", 129.99));
                orden.agregarProducto(ProductoFactory.crearProducto("MON-002", "Monitor Gaming 27 pulgadas", 299.99));
                orden.agregarProducto(ProductoFactory.crearProducto("MOU-003", "Mouse Gaming", 49.99));
                orden.agregarProducto(ProductoFactory.crearProducto("AUD-004", "Audifonos Gaming", 79.99));
                break;
                
            default:
                System.out.println("Tipo de orden no reconocido: " + tipoOrden);
                break;
        }
        
        return orden;
    }
    
    public static Orden crearOrdenConDuplicados(Producto producto, int cantidad) {
        Orden orden = crearOrden();
        
        if (ProductoFactory.esProductoValido(producto) && cantidad > 0) {
            for (int i = 0; i < cantidad; i++) {
                orden.agregarProducto(producto);
            }
        }
        
        return orden;
    }
    
    public static List<Orden> crearOrdenesEjemplo(int cantidad) {
        List<Orden> ordenes = new ArrayList<>();
        
        String[] tipos = {"BASICA", "PREMIUM", "GAMING"};
        
        for (int i = 0; i < cantidad; i++) {
            String tipo = tipos[i % tipos.length];
            Orden orden = crearOrdenEjemplo(tipo);
            ordenes.add(orden);
        }
        return ordenes;
    }
    
    public static boolean esOrdenValida(Orden orden) {
        return orden != null && 
               orden.getId() > 0 && 
               orden.getProductos() != null && 
               !orden.getProductos().isEmpty();
    }
    
    public static int obtenerSiguienteId() {
        return contadorId + 1;
    }
}
