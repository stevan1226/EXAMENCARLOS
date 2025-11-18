package examen12;
public class platoComida extends itemMenu {
    private boolean vegano;

    public platoComida(String id, String nombre, double precio, boolean vegano) {
        super(id, nombre, precio);
        this.vegano = vegano;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " - Vegano: " + (vegano ? "Sí" : "No");
    }
}


