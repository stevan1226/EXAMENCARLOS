package examen12;
public class bebida extends itemMenu {
    private int ml;

    public bebida(String id, String nombre, double precio, int ml) {
        super(id, nombre, precio);
        this.ml = ml;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " - " + ml + "ml";
    }
}


