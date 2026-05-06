package ni.edu.uam.modelos;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Cajero {
    private String nombre;
    private Cocina cocina;


    public Cajero(String nombre, Cocina cocina) {
        this.nombre = nombre;
        this.cocina = cocina;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Cocina getCocina() {
        return cocina;
    }

    public void setCocina(Cocina cocina) {
        this.cocina = cocina;
    }

    public void recibirPedido(Cliente cliente, ArrayList<Producto> productos) {
        JOptionPane.showMessageDialog(null,
                "CAJERO " + this.nombre + ": ¡Listo" + cliente.getNombre() + "! Ya registré tu pedido...",
                "Caja", JOptionPane.INFORMATION_MESSAGE);

        Pedido nuevoPedido = new Pedido(cliente);
        for (Producto p : productos) {
            nuevoPedido.agregarProducto(p);
        }

        enviarACocina(nuevoPedido);
    }

    private void enviarACocina(Pedido pedido) {
        JOptionPane.showMessageDialog(null,
                "CAJERO: Orden ya registrada. Enviando el ticket a la cocina...",
                "Caja", JOptionPane.INFORMATION_MESSAGE);

        this.cocina.prepararPedido(pedido, this);
    }

    public void notificarPedidoListo(Pedido pedido) {
        JOptionPane.showMessageDialog(null,
                "CAJERO: La cocina me informa que el pedido está " + pedido.getEstado() + ".\nLlamando al cliente...",
                "Caja", JOptionPane.INFORMATION_MESSAGE);

        notificarCliente(pedido.getCliente());
    }

    private void notificarCliente(Cliente cliente) {
        // pasamos el mensaje al cliente
        cliente.recibirNotificacion();
    }
}