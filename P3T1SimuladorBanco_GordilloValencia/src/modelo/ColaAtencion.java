package modelo;

public class ColaAtencion {
	private Nodo frente;
	private Nodo fin;
	private int tamanio;
	
	public ColaAtencion() {
		frente = null;
		fin = null;
		tamanio = 0;
	}
	
	public void encolar(Cliente cliente) {
		Nodo nuevo = new Nodo(cliente);
		
		if(fin == null) {
			frente = nuevo;
			fin = nuevo;
			
		}else {
			fin.setSiguiente(nuevo);
			fin = nuevo;
		}
		tamanio++;
	}
	
	public Cliente desencolar() {
        if (frente == null) {
            return null;
        }

        Cliente cliente = frente.getCliente();
        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }
        tamanio--;
        return cliente;
    }
	public Cliente buscarPrioritario() {
        Nodo actual = frente;
        while (actual != null) {
            if (actual.getCliente().isPrioritario()) {
                return actual.getCliente();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamaño() {
        return tamanio;
    }

    public Nodo getFrente() {
        return frente;
    }
	
	
}
