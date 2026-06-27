package gestion;

/**
 * Clase que representa un producto dentro del sistema de inventario.
 * Aplica conceptos de encapsulamiento, atributos, constructores y métodos.
 */
public class Producto {
    // 1. Atributos (Propiedades del objeto)
    private String id;
    private String nombre;
    private double precio;
    private int cantidadStock;

    // 2. Constructor: Inicializa los atributos al instanciar el objeto
    public Producto(String id, String nombre, double precio, int cantidadStock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    // 3. Métodos de comportamiento (Lógica de negocio)

    /**
     * Incrementa la cantidad en stock del producto.
     * @param cantidad Cantidad de piezas que ingresan
     */
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.cantidadStock += cantidad;
            System.out.println("-> Stock actualizado. Se sumaron " + cantidad + " unidades a: " + this.nombre);
        } else {
            System.out.println("-> Error: La cantidad a agregar debe ser mayor a cero.");
        }
    }

    /**
     * Reduce la cantidad en stock si hay suficiente disponibilidad.
     * @param cantidad Cantidad de piezas a vender o retirar
     */
    public void vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.cantidadStock) {
            this.cantidadStock -= cantidad;
            double total = cantidad * this.precio;
            System.out.println("-> Venta exitosa: " + cantidad + "x " + this.nombre + " | Total: $" + total);
        } else {
            System.out.println("-> Error: Stock insuficiente o cantidad inválida para vender " + this.nombre);
        }
    }

    /**
     * Muestra en consola la información detallada del producto.
     */
    public void mostrarInformacion() {
        System.out.println("========== PRODUCTO: " + id + " ==========");
        System.out.println("Nombre:   " + nombre);
        System.out.println("Precio:   $" + precio);
        System.out.println("Stock:    " + cantidadStock + " piezas");
        System.out.println("====================================\n");
    }

    // Métodos Getter y Setter (Para acceder y modificar atributos privados de forma segura)
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidadStock() { return cantidadStock; }
}
