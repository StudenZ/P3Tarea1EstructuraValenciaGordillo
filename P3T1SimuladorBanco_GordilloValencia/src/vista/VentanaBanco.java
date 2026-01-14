package vista;
import controlador.BancoControlador;
import modelo.Cliente;
import modelo.ResultadoAtencion;
import modelo.Banco;

import javax.swing.*;
import java.awt.*;

public class VentanaBanco extends JFrame {

	private BancoControlador controlador;
    private PanelCola panelCola;

    private JTextField txtNombre;
    private JCheckBox chkPrioritario;
    private JLabel lblClientes;
    private JLabel lblTiempo;

    public VentanaBanco() {
        controlador = new BancoControlador();

        setTitle("Banco Nacional");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // ================= BARRA SUPERIOR =================
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(0, 70, 140));
        panelSuperior.setPreferredSize(new Dimension(750, 60));

        JLabel titulo = new JLabel("BANCO NACIONAL - SISTEMA DE ATENCIÓN");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelSuperior.add(titulo);

        // ================= PANEL CENTRAL =================
        panelCola = new PanelCola();
        JScrollPane scroll = new JScrollPane(panelCola);

        // ================= PANEL INFERIOR =================
        JPanel panelInferior = new JPanel();
        panelInferior.setBorder(BorderFactory.createTitledBorder("Ingreso de clientes"));
        panelInferior.setLayout(new GridLayout(3, 2, 10, 10));

        panelInferior.add(new JLabel("Nombre del cliente:"));
        txtNombre = new JTextField();
        panelInferior.add(txtNombre);

        chkPrioritario = new JCheckBox("Cliente prioritario");
        panelInferior.add(chkPrioritario);

        lblClientes = new JLabel("Clientes en cola: 0");
        panelInferior.add(lblClientes);

        JButton btnAgregar = new JButton("Agregar a la cola");
        JButton btnAtender = new JButton("Atender clientes");

        panelInferior.add(btnAgregar);
        panelInferior.add(btnAtender);

        // ================= EVENTOS =================
        btnAgregar.addActionListener(e -> agregarCliente());
        btnAtender.addActionListener(e -> atenderClientes());

        // ================= ARMADO FINAL =================
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private void agregarCliente() {
        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del cliente");
            return;
        }

        boolean prioritario = chkPrioritario.isSelected();
        Cliente c = controlador.agregarCliente(nombre, prioritario);

        panelCola.agregarCliente(c);
        txtNombre.setText("");
        chkPrioritario.setSelected(false);

        lblClientes.setText("Clientes en cola: " + controlador.getCantidadClientes());
    }

    private void atenderClientes() {
    	new Thread(() -> {

            ResultadoAtencion resultado = controlador.atenderTodos();

            panelCola.limpiar();
            lblClientes.setText("Clientes en cola: 0");

            String mensaje =
                    "Clientes atendidos: " + resultado.getClientesAtendidos() + "\n" +
                    "Tiempo total de ejecución: " + resultado.getTiempoTotal() + " ms\n" +
                    "Tiempo promedio por cliente: " + resultado.getTiempoPromedio() + " ms";

            JOptionPane.showMessageDialog(this, mensaje,
                    "Resultados de la atención",
                    JOptionPane.INFORMATION_MESSAGE);

        }).start();
}
}
