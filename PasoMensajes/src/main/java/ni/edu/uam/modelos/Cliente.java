
package ni.edu.uam.modelos;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // cliente inicia la comunicación
    public void hacerPedido(Cajero cajero, ArrayList<Producto> listaProductos) {
        JOptionPane.showMessageDialog(null,
                "CLIENTE " + this.nombre + ": Gracias por hacer mi pedido.",
                "Cliente interactuando", JOptionPane.PLAIN_MESSAGE);

        cajero.recibirPedido(this, listaProductos);
    }

    // cliente reacciona a la notificación final
    public void recibirNotificacion() {
        JOptionPane.showMessageDialog(null,
                "CLIENTE " + this.nombre + ": ¡Excelente! Voy a recoger mi orden. ¡Gracias!",
                "Cliente interactuando", JOptionPane.PLAIN_MESSAGE);
    }
}