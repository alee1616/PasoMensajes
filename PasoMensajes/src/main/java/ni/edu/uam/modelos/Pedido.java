package ni.edu.uam.modelos;
import java.util.ArrayList;

public class Pedido {

    // atributos privados
    private ArrayList<Producto> productos; // lista de productos en el pedido
    private String estado;
    private Cliente cliente;

    public Pedido() {
    }

    public Pedido(Cliente cliente) {
        this.productos = new ArrayList<>();
        this.estado = "Creado";
        this.cliente = cliente;
    }

    // metodo para agg productos al pedido
    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    // getters y ssetters
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}