package examen12;
public class main {
    public main(String[] args) {

        GestorPedidos g = new GestorPedidos();

    
        g.add(new platoComida("Plato1", "Pizza", 11000, false));
        g.add(new platoComida("Plato2", " ensalada", 8000, true));
        g.add(new bebida("Bebida1", "Agua", 2000, 600));
        g.add(new bebida("Bebida2", " coca cola ", 2500, 350));

        double total = 0;

        System.out.println(" Pedido ");
        for (itemMenu m : g.lista) {
            System.out.println(m.obtenerDetalles());
            total += m.getPrecio();
        }

        System.out.println("\nTotal final: $" + total);
    } 
}


