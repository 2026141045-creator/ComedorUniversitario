package comedor;

/** Datos de un estudiante que usa el comedor. */
public class Estudiante {
	private final String codigo;
	private final String nombre;
	private final boolean preferencial; // gestante o con discapacidad

	public Estudiante(String codigo, String nombre, boolean preferencial) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.preferencial = preferencial;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public boolean isPreferencial() {
		return preferencial;
	}
}
