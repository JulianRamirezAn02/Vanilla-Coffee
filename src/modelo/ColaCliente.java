package modelo;

public class ColaCliente {
    private Nodo cabeza;
    private int tamanno=0;

    public void enqueue(Cliente cliente){
        if (cabeza==null) {
            cabeza=new Nodo(cliente);
            tamanno++;
        }
        else{
            Nodo actual= cabeza;
            while (actual.getSiguiente()!=null) {                
                actual=actual.getSiguiente();
            }
            actual.setSiguiente(new Nodo(cliente));
            tamanno++;
        }
        
    }
    public void imprimir(){
        if (cabeza==null) {
            System.out.println("Esta vacia la cola");
        }
        else{
            Nodo n;
            n=cabeza;
            while (n!=null) {      
                System.out.println(n.getCliente().toString());
                n=n.getSiguiente();
            }
        }
    }
    public void dequeue(){
        cabeza=cabeza.getSiguiente();
        tamanno--;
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
}
