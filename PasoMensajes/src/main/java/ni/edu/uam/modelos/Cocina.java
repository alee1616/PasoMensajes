package ni.edu.uam.modelos;
import javax.swing.JOptionPane;

public class Cocina {

    public void prepararPedido(Pedido pedido, Cajero cajero) {

        // actualización de estado usando el setter
        pedido.setEstado("En preparación");
        JOptionPane.showMessageDialog(null,
                "COCINA: Recibiendo orden del cliente \nTomará unos minutos..." + pedido.getCliente().getNombre() + ".\nEstado: " + pedido.getEstado(),
                "Pantalla de Cocina", JOptionPane.WARNING_MESSAGE);

        // simulación que la cocina termina
        pedido.setEstado("Listo");

        JOptionPane.showMessageDialog(null,
                "COCINA: El pedido ya está preparado.\n-Avisando al cajero...",
                "Pantalla de Cocina", JOptionPane.INFORMATION_MESSAGE);

        //paso de mensaje de vuelta al cajero
        cajero.notificarPedidoListo(pedido);
    }
}