package tallerpoo.ejercicio10;

import java.util.ArrayList;

public class Compra {
    int numero;
    String fecha;
    Cliente cliente;
    ArrayList<Producto> productos;

    public Compra(int numero, String fecha, Cliente cliente) {
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            total = total + productos.get(i).calcularSubtotal();
        }
        return total;
    }

    public void mostrarInformacion() {
        System.out.println("Compra numero: " + numero);
        System.out.println("Fecha: " + fecha);
        cliente.mostrarInformacion();
        System.out.println("Productos comprados:");
        for (int i = 0; i < productos.size(); i++) {
            productos.get(i).mostrarInformacion();
        }
        System.out.println("Total a pagar: $" + calcularTotal());
    }
}
