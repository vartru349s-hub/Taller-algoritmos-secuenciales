package tallerpoo.ejercicio10;

public class Ejercicio10 {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Juan", "juan@email.com", "123456789");
        Compra compra = new Compra(1001, "05/08/2026", cliente);

        Producto producto1 = new Producto("Cuaderno", 8000, 2);
        Producto producto2 = new Producto("Lapiz", 1500, 3);

        compra.agregarProducto(producto1);
        compra.agregarProducto(producto2);
        compra.mostrarInformacion();
    }
}
