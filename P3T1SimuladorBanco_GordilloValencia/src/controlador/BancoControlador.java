package controlador;
import modelo.Banco;
import modelo.ResultadoAtencion;
import modelo.Cliente;

import java.util.Random;

public class BancoControlador {
	private Banco banco;
    private int contadorClientes;

    public BancoControlador() {
        banco = new Banco();
        contadorClientes = 1;
    }

    public Cliente agregarCliente(String nombre, boolean prioritario) {
        Cliente cliente = new Cliente(contadorClientes++, nombre, prioritario);
        banco.getCola().encolar(cliente);
        return cliente;
    }

    public int getCantidadClientes() {
        return banco.getCola().getTamaño();
    }

    // 🔥 ESTE ES EL MÉTODO QUE FALTA
    public ResultadoAtencion atenderTodos() {

        long inicio = System.nanoTime();
        int atendidos = 0;

        while (banco.getCola().getTamaño() > 0) {
            Cliente c = banco.getCola().desencolar();
            if (c != null) {
                try {
                    Thread.sleep(c.getTiempoAtencion());
                } catch (InterruptedException ignored) {}
                atendidos++;
            }
        }

        long fin = System.nanoTime();

        return new ResultadoAtencion(
                (fin - inicio) / 1_000_000,
                atendidos
        );
    }
}
