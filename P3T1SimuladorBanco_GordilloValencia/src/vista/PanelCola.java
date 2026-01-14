package vista;

import modelo.Cliente;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PanelCola extends JPanel {

	private List<Cliente> clientes;

    public PanelCola() {
        clientes = new ArrayList<>();
        setPreferredSize(new Dimension(700, 220));
        setBackground(new Color(245, 245, 245)); // gris suave tipo banco
    }

    public void agregarCliente(Cliente c) {
        clientes.add(c);
        repaint();
    }

    public void removerCliente(Cliente c) {
        clientes.remove(c);
        repaint();
    }

    public void limpiar() {
        clientes.clear();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int x = 20;
        int y = 60;
        int ancho = 130;
        int alto = 80;
        int posicion = 1;

        for (Cliente c : clientes) {

            // Color según prioridad
            if (c.isPrioritario()) {
                g.setColor(new Color(255, 215, 0)); // dorado
            } else {
                g.setColor(new Color(173, 216, 230)); // azul claro
            }

            g.fillRoundRect(x, y, ancho, alto, 15, 15);
            g.setColor(Color.DARK_GRAY);
            g.drawRoundRect(x, y, ancho, alto, 15, 15);

            // Posición
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString(posicion + "°", x + 10, y + 20);

            // Nombre
            g.setFont(new Font("Arial", Font.PLAIN, 12));
            g.drawString(c.getNombre(), x + 10, y + 40);

            // Tipo
            g.setFont(new Font("Arial", Font.ITALIC, 11));
            g.drawString(
                c.isPrioritario() ? "PRIORITARIO" : "NORMAL",
                x + 10,
                y + 60
            );

            x += ancho + 15;
            posicion++;
        }
    }
}
