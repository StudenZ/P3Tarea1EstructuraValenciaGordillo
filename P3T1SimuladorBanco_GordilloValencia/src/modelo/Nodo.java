package modelo;

public class Nodo {
	private Cliente cliente;
	private Nodo siguiente;
	
	public Nodo(Cliente cliente) {
		this.cliente = cliente;
		this.siguiente = siguiente;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public Nodo getSiguiente() {
		return siguiente;
	}

	public void setSiguiente(Nodo siguiente) {
		this.siguiente = siguiente;
	}
	
	
}
