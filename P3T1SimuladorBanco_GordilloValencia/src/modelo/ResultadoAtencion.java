package modelo;

public class ResultadoAtencion {
	private long tiempoTotal;
    private int clientesAtendidos;

    public ResultadoAtencion(long tiempoTotal, int clientesAtendidos) {
        this.tiempoTotal = tiempoTotal;
        this.clientesAtendidos = clientesAtendidos;
    }

    public long getTiempoTotal() {
        return tiempoTotal;
    }

    public int getClientesAtendidos() {
        return clientesAtendidos;
    }

    public long getTiempoPromedio() {
        if (clientesAtendidos == 0) return 0;
        return tiempoTotal / clientesAtendidos;
    }
}
