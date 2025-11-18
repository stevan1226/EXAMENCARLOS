package examen12;
 public class itemMenu {
    private String id;
    private String nombre;
    private double precio;

    public itemMenu(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public double getPrecio() { return precio; }

    public String obtenerDetalles() {
        return id + ": " + nombre + " ($" + precio + ")";
    }
}

