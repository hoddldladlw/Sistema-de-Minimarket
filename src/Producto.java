public class Producto { //Maria Fernanda Chaparro, Matias Nuñez Blanco
    private String nombre;
    private double precio;
    private int stock;

    public Producto() {

    }
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;

    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(Double precio){
        this.precio = precio;
    }
    public int getStock(){
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public void mostrarInfo(){
        System.out.println("Nombre del Producto " + nombre);
        System.out.println("Precio " + precio);
        System.out.println("Stock " + stock);
        System.out.println("----------------------------------------");
    }



}
