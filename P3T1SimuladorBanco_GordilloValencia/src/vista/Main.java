package vista;
import vista.VentanaBanco;
public class Main {

	
	    public static void main(String[] args) {
	        javax.swing.SwingUtilities.invokeLater(() -> {
	            new VentanaBanco().setVisible(true);
	        });
	    }
	}
