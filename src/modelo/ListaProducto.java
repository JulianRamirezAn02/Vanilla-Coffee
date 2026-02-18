package modelo;

public class ListaProducto {
    private Nodo cabeza;
    private int tamanno;

    public void insertar(Producto producto){
        if (cabeza==null) {
            Nodo nuevo=new Nodo(producto);
            cabeza=nuevo;
            tamanno++;
        }
        else{
            Nodo actual=cabeza;
            while (actual.getSiguiente()!=null) {                
                actual=actual.getSiguiente();
            }
            actual.setSiguiente(new Nodo(producto));
            tamanno++;
        }
        
    }
    
    public void eliminarCero(){
        Nodo n = cabeza;
        int contador = 1;
            while (n != null) {
            if (n.getProducto().getCantidad() == 0) {
                eliminar(contador);
            } else {
                contador++;
            }
            n = n.getSiguiente();
        }
    }
    
    public Producto eliminar(int posicion){
        if (cabeza == null) {
            System.out.println("Error");
            return null;
        } else if (tamanno < posicion) {
            System.out.println("Posicion erronea");
            return null;
        } else {
            Nodo n = cabeza;
            Nodo eliminado = null;
            for (int i = 1; i < posicion; i++) {
                eliminado = n;
                n = n.getSiguiente();
            }
            tamanno--;
            if (eliminado == null) {
                cabeza = cabeza.getSiguiente();
                return n.getProducto();
            } else {
                eliminado.setSiguiente(n.getSiguiente());
                return n.getProducto();
            }
        }
    }
    public Producto eliminar(){
        if (cabeza == null) {
            System.out.println("Error");
            return null;
        } else {
            Nodo n = cabeza;
            Nodo eliminado = null;
            for (int i = 1; i < tamanno; i++) {
                eliminado = n;
                n = n.getSiguiente();
            }
            tamanno--;
            if (eliminado == null) {
                cabeza = cabeza.getSiguiente();
                return n.getProducto();
            } else {
                eliminado.setSiguiente(n.getSiguiente());
                return n.getProducto();
            }
        }
    }
    
    public void imprimir(){
        if (cabeza==null) {
            System.out.println("Esta vacio");
        }
        else{
            Nodo n;
            n= cabeza;
            while (n!= null) {            
                System.out.println(n.getProducto().toString());
                n=n.getSiguiente();
            }   
        }
    }
    
    public int valorTotal(){
        Nodo n= cabeza;
        int total=0;
        while (n!=null) {            
            total=total+n.getProducto().getPrecio();
            n=n.getSiguiente();
        }
        return total;
    }
    
    public void ordenamientoBurbuja(){//en este codigo el mayor sale a flote
        if (cabeza==null) {
            System.out.println("Error");
        }
        else{
            boolean intercambio = true;//si se quiere modificar, cambiar el signo de menor a mayor
            while (intercambio) {
                intercambio = false;
                Nodo n = cabeza;
                while (n.getSiguiente() != null) {
                    if (n.getProducto().getCantidad()< n.getSiguiente().getProducto().getCantidad()) {
                        Producto temp = n.getProducto();
                        n.setProducto(n.getSiguiente().getProducto());
                        n.getSiguiente().setProducto(temp);
                        intercambio = true;
                    }
                    n = n.getSiguiente();
                }
            }
        }
    }
    
    public Nodo getCabeza() {
        return cabeza;
    }

    public void setCabeza(Nodo cabeza) {
        this.cabeza = cabeza;
    }

    public int getTamanno() {
        return tamanno;
    }

    public void setTamanno(int tamanno) {
        this.tamanno = tamanno;
    }

    @Override
    public String toString() {
        return "ListaProducto{" + "cabeza=" + cabeza + ", tamanno=" + tamanno + '}';
    }

    
    
    
}
