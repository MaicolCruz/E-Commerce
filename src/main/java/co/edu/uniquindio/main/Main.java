package co.edu.uniquindio.main;

import co.edu.uniquindio.factory.OrdenFactory;
import co.edu.uniquindio.factory.ProductoFactory;
import co.edu.uniquindio.model.Orden;
import co.edu.uniquindio.model.Producto;
import co.edu.uniquindio.service.SistemaDePedidos;

public class Main {
    /* DECISION DE DISENO: Se usa ArrayList porque:
    1. Permite productos duplicados (mismo producto varias veces)
    2. Mantiene el orden de insercion (util para reportes)
    3. Acceso eficiente por indice O(1)
    4. Es la implementacion mas simple para este caso de uso
*/
    public static void main(String[] args) {
        System.out.println("= SISTEMA DE PROCESAMIENTO DE PEDIDOS=\n");
        
        //creo instancia de pedidos
        SistemaDePedidos sistema = new SistemaDePedidos();

        Producto[] productosComunes = ProductoFactory.crearProductosComunes();
        
        //agrego productos
        for (Producto producto : productosComunes) {
            if (ProductoFactory.esProductoValido(producto)) {
                sistema.agregarProductoAlCatalogo(producto);
            }
        }
        
        System.out.println("Productos agregados exitosamente.\n");
        
        //creo una orden
        Orden orden1 = OrdenFactory.crearOrdenEjemplo("PREMIUM");
        Orden orden2 = OrdenFactory.crearOrdenEjemplo("GAMING");
        Orden orden3 = OrdenFactory.crearOrdenEjemplo("BASICA");
        
        //prueba de duplicados
        Producto teclado = sistema.buscarProducto("TEC-001");
        if (teclado != null) {
            orden2.agregarProducto(teclado);
        }
        
        System.out.println("Orden creada exitosamente\n");
        
        //registro en el sistema
        System.out.println("Registrando ordenes en el sistema..");
        sistema.registrarOrden(orden1);
        sistema.registrarOrden(orden2);
        sistema.registrarOrden(orden3);
        System.out.println("Ordenes registradas exitosamente\n");
        
        //estado de la cola de pedidos con generico
        SistemaDePedidos.imprimirColeccion("COLA DE PEDIDOS PENDIENTES", sistema.getColaDePedidos());
        
        //procesamos las ordenes 1 por 1
        System.out.println("\n=== PROCESANDO ORDENES ===");
        Orden ordenProcesada;
        int contadorProcesadas = 0;
        
        do {
            ordenProcesada = sistema.procesarSiguienteOrden();
            if (ordenProcesada != null) {
                contadorProcesadas++;
                System.out.println("Orden procesada exitosamente.\n");
            }
        } while (ordenProcesada != null);
        
        System.out.println("Total de ordenes procesadas: " + contadorProcesadas);
        
        //miramos si la cola esta vacia
        SistemaDePedidos.imprimirColeccion("ESTADO FINAL DE LA COLA", sistema.getColaDePedidos());
        
        // obtenerProductosUnicos() con la orden 2
        System.out.println("\n= VERIFICACION: PRODUCTOS UNICOS =");
        System.out.println("Productos en la Orden #" + orden2.getId() + " (con duplicados):");
        SistemaDePedidos.imprimirColeccion("TODOS LOS PRODUCTOS", orden2.getProductos());
        
        System.out.println("\nProductos unicos en la Orden #" + orden2.getId() + " (sin duplicados):");
        SistemaDePedidos.imprimirColeccion("PRODUCTOS UNICOS", orden2.obtenerProductosUnicos());
        
        //busqueda eficiente por SKU
        System.out.println("\n= DEMOSTRACION: BUSQUEDA POR SKU =");
        Producto productoEncontrado = sistema.buscarProducto("TEC-001");
        if (productoEncontrado != null) {
            System.out.println("Producto encontrado: " + productoEncontrado);
        } else {
            System.out.println("Producto no encontrado.");
        }
        
        //funcionalidades adicionales de los factories
        System.out.println("\n= DEMOSTRACION: FACTORIES ADICIONALES =");
        
        //creamos nueva orden con productos duplicados
        Producto mouse = sistema.buscarProducto("MOU-003");
        if (mouse != null) {
            Orden ordenDuplicados = OrdenFactory.crearOrdenConDuplicados(mouse, 3);
            System.out.println("Orden creada con productos duplicados:");
            SistemaDePedidos.imprimirColeccion("ORDEN CON DUPLICADOS", ordenDuplicados.getProductos());
        }
        
        //multiples ordenes 
        System.out.println("\nCreando multiples ordenes de ejemplo:");
        var ordenesEjemplo = OrdenFactory.crearOrdenesEjemplo(3);
        SistemaDePedidos.imprimirColeccion("ORDENES DE EJEMPLO", ordenesEjemplo);
        
        System.out.println("\n=== SIMULACION COMPLETADA ===");
        System.out.println("Patron Factory implementado exitosamente!");
        System.out.println("Estructura de carpetas organizada correctamente!");
    }
}