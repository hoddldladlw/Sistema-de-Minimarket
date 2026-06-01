public class Main {
    public static void main(String[] args) {

        Producto p1 = new Producto("Pan dulce",  2500,  15);
        Producto p2 = new Producto("Torta",9990 , 12);
        Producto p3 = new Producto("ChocolateTrencito",  2990, 12);

        Compra miCompra = new Compra("Roberto Jaque");

        miCompra.agregarProducto(p1);
        miCompra.agregarProducto(p2);

        miCompra.mostrarCompra();

        double totaldePago = miCompra.calcularTotal();





    }
}