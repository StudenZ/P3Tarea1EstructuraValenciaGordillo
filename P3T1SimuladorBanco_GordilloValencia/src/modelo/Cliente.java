package modelo;

public class Cliente {
	 private int id;
	    private String nombre;
	    private boolean prioritario;
	    private int tiempoAtencion; // ms

	    public Cliente(int id, String nombre, boolean prioritario) {
	        this.id = id;
	        this.nombre = nombre;
	        this.prioritario = prioritario;
	        this.tiempoAtencion = 500 + (int)(Math.random() * 1000); // 0.5 - 1.5 s
	    }

	    public int getId() { return id; }
	    public String getNombre() { return nombre; }
	    public boolean isPrioritario() { return prioritario; }
	    public int getTiempoAtencion() { return tiempoAtencion; }

	    @Override
	    public String toString() {
	        return nombre + (prioritario ? " (Prioritario)" : "");
	    }
	
}
