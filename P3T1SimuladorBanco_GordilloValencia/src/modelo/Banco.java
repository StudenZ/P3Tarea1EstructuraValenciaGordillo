package modelo;

public class Banco {
    private ColaAtencion cola;

    public Banco() {
        cola = new ColaAtencion();
    }

    public ColaAtencion getCola() {
        return cola;
    }

    // Algoritmo FIFO
    public ResultadoAtencion atenderFIFO() {

        long inicio = System.nanoTime();
        int atendidos = 0;

        while (!cola.estaVacia()) {
            Cliente cliente = cola.desencolar();

            try {
                Thread.sleep(cliente.getTiempoAtencion());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            atendidos++;
        }

        long fin = System.nanoTime();
        return new ResultadoAtencion(fin - inicio, atendidos);
    }

    // Algoritmo con prioridad (búsqueda lineal)
    public ResultadoAtencion atenderConPrioridad() {

        long inicio = System.nanoTime();
        int atendidos = 0;

        while (!cola.estaVacia()) {
            Cliente prioritario = cola.buscarPrioritario();

            if (prioritario != null) {
                atenderClientePrioritario(prioritario);
            } else {
                cola.desencolar();
            }

            atendidos++;
        }

        long fin = System.nanoTime();
        return new ResultadoAtencion(fin - inicio, atendidos);
    }

    // O(n)
    private void atenderClientePrioritario(Cliente cliente) {

        Nodo actual = cola.getFrente();
        Nodo anterior = null;

        while (actual != null) {
            if (actual.getCliente().equals(cliente)) {
                if (anterior == null) {
                    cola.desencolar();
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                }
                break;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }

        try {
            Thread.sleep(cliente.getTiempoAtencion());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
