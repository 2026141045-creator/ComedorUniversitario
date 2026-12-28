package comedor;

/**
 * Datos de un estudiante que usa el comedor.
 *
 * @author Proyecto Comedor Universitario
 */
public class Estudiante {
	private final String codigo;
	private final String nombre;
	private final boolean preferencial; // gestante o con discapacidad

	/**
	 * Crea un estudiante.
	 *
	 * @param codigo codigo unico
	 * @param nombre nombre completo
	 * @param preferencial true si es gestante o tiene discapacidad
	 */
	public Estudiante(String codigo, String nombre, boolean preferencial) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.preferencial = preferencial;
	}

	/**
	 * Devuelve el codigo.
	 *
	 * @return el codigo del estudiante
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * Devuelve el nombre.
	 *
	 * @return el nombre del estudiante
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Indica si tiene atencion preferencial.
	 *
	 * @return true si es preferencial
	 */
	public boolean isPreferencial() {
		return preferencial;
	}
}
