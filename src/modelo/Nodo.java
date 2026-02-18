package modelo;

public class Nodo {
    private Producto producto;
    private Nodo siguiente;
    private Cliente cliente;

    //Nodo para el la lista de productos.//
    
    public Nodo(Producto dato) {
        this.producto = dato;
        this.siguiente = null;
    }
    public Nodo(Producto dato,Nodo siguiente) {
        this.producto = dato;
        this.siguiente = siguiente;
    }
    
    //Nodo para la cola de clientes.//

    public Nodo(Cliente cliente) {
        this.cliente = cliente;
        this.siguiente = null;
    }
    public Nodo(Cliente cliente, Nodo siguiente) {
        this.cliente = cliente;
        this.siguiente = siguiente;
    }
    
    //Metodos get y set
    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
}
