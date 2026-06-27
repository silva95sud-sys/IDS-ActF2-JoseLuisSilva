package gestion;

/**
 * Clase principal que contiene el método main.
 * Se encarga de la instanciación de objetos y la prueba de los métodos.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO SISTEMA DE GESTIÓN DE INVENTARIO ---\n");

        // 1. Instanciación de objetos (Creación de productos usando el constructor)
        Producto prod1 = new Producto("P001", "Filtro de Aceite", 250.00, 15);
        Producto prod2 = new Producto("P002", "Balatas Delanteras", 850.50, 8);

        // 2. Prueba de métodos: Mostrar estado inicial
        System.out.println("ESTADO INICIAL DEL INVENTARIO:");
        prod1.mostrarInformacion();
        prod2.mostrarInformacion();

        // 3. Prueba de métodos: Simulación de movimientos (Ventas y Entradas)
        System.out.println("EJECUTANDO OPERACIONES:");
        prod1.vender(3);       // Venta válida
        prod2.agregarStock(5);  // Incremento de stock
        prod1.vender(20);      // Intento de venta que excede el stock (Debe marcar error)
        
        System.out.println();

        // 4. Mostrar estado final para verificar los cambios
        System.out.println("ESTADO FINAL DEL INVENTARIO:");
        prod1.mostrarInformacion();
        prod2.mostrarInformacion();
    }
}
