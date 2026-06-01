import java.util.ArrayList;

public class Compra {
    private String nombreCliente;
    private ArrayList<Producto> productos;

    public Compra (){

    }
    public Compra (String nombreCliente) {
        this.nombreCliente = nombreCliente;
        this.productos = new ArrayList<>();

    }
    public void agregarProducto(Producto producto) {
        this.productos.add(producto);


    }
    public void mostrarCompra() {
        System.out.println("Nombre cliente: " + nombreCliente);
        System.out.println("Compra:");
        for (int i = 0; i < productos.size(); i++) {
            productos.get(i).mostrarInfo();

        }
    }
        public double calcularTotal(){
            double total = 0;
            for (int i = 0; i< productos.size(); i++) {
                total = total + productos.get(i).getPrecio();

            }
            return total;
        }


    }


