package ni.edu.uam;

import ni.edu.uam.modelos.*;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null,
                "Bienvenido a la Cafetería GUILLÉN \nIniciando Pedido...",
                "Inicio del Sistema", JOptionPane.INFORMATION_MESSAGE);

        Cocina cocina = new Cocina();
        Cajero cajero = new Cajero("Elver Dulero", cocina);

        // iinteracción con el usuario para crear el Cliente
        String nombreIngresado = JOptionPane.showInputDialog(null,
                "Por favor, ingresa el nombre del cliente para tomar la orden:",
                "Datos del Cliente", JOptionPane.QUESTION_MESSAGE);

        // validación si el usuario cancela o deja en blanco
        if (nombreIngresado == null || nombreIngresado.trim().isEmpty()) {
            nombreIngresado = ""; //
        }

        Cliente cliente = new Cliente(nombreIngresado);
        ArrayList<Producto> miOrden = new ArrayList<>();

        // menu interactivo
        String[] menuOpciones = {
                "Café Americano ($2.50)",
                "Capuccino ($3.50)",
                "Panini de Jamón ($4.00)",
                "Brownie ($2.00)",
                "Tarta de Manzana ($3.70)",
                "Frapuccino ($2.00)",
                "Té Verde ($1.50)",
                "Muffin ($1.00)",
                "Sandwich de queso ($1.75)",
                ""

        };

        boolean seguirComprando = true;

        while (seguirComprando) {

            // menu desplegableee
            String seleccion = (String) JOptionPane.showInputDialog(null,
                    "Selecciona un producto para agregar al carrito:",
                    "Menú",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    menuOpciones,
                    menuOpciones[0]);

            // Si el usuario elige un producto y le da a Aceptar
            if (seleccion != null) {

                // evaluamos qué eligió y lo agregamos al ArrayList
                if (seleccion.contains("Americano")) {
                    miOrden.add(new Producto("Café Americano", 2.50));
                } else if (seleccion.contains("Capuccino")) {
                    miOrden.add(new Producto("Capuccino", 3.50));
                } else if (seleccion.contains("Panini")) {
                    miOrden.add(new Producto("Panini de Jamón", 4.00));
                } else if (seleccion.contains("Brownie")) {
                    miOrden.add(new Producto("Brownie", 2.00));
                } else if (seleccion.contains("Tarta")) {
                    miOrden.add(new Producto("Tarta de Manzana", 3.70));
                }else if (seleccion.contains("Frapuccino")) {
                    miOrden.add(new Producto("Frapuccino", 2.00));
                } else if (seleccion.contains("Té Verde")) {
                    miOrden.add(new Producto("Té Verde", 1.50));
                } else if (seleccion.contains("Muffin")) {
                    miOrden.add(new Producto("Muffin", 1.00));
                } else if (seleccion.contains("Sandwich")) {
                    miOrden.add(new Producto("Sandwich de queso", 1.75));
                }

                // preguntar si quiere algo más
                int respuesta = JOptionPane.showConfirmDialog(null,
                        "Producto agregado. ¿Desea el cliente agregar otro producto a tu orden?",
                        "Continuar comprando", JOptionPane.YES_NO_OPTION);

                if (respuesta != JOptionPane.YES_OPTION) {
                    seguirComprando = false; // sale del ciclo si dice que no
                }
            } else {

                // si le da a dcancelar en el menú
                seguirComprando = false;
            }
        }

        // validar que la orden no esté vacía antes de iniciar el paso de mensajes
        if (miOrden.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No agregaste ningún producto. Cancelado.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
        } else {

            // mostrar resumen de la orden antes de procesar
            StringBuilder resumen = new StringBuilder("Resumen de la orden:\n\n");
            double total = 0;
            for (Producto p : miOrden) {
                resumen.append("- ").append(p.getNombre()).append(" ($").append(p.getPrecio()).append(")\n");
                total += p.getPrecio();
            }
            resumen.append("\nTotal a pagar: $").append(total);

            JOptionPane.showMessageDialog(null, resumen.toString(), "Ticket Previo", JOptionPane.INFORMATION_MESSAGE);

            // el objeto cliente se comunica con el objeto cajero enviando la lista
            cliente.hacerPedido(cajero, miOrden);
        }

        JOptionPane.showMessageDialog(null,
                "Fin de su pedido.",
                "Muchas Gracias...", JOptionPane.INFORMATION_MESSAGE);
    }
}