package comedor;

/**
 * Una racion entregada. NeoDatis guarda estos objetos en la base de datos.
 *
 * @author Proyecto Comedor Universitario
 */
public class Atencion {

	private final String codigo;
	private final String fecha;
	private final int orden; // posicion en la pila

	/**
	 * Crea una atencion.
	 *
	 * @param codigo codigo del estudiante
	 * @param fecha  dia de la atencion
	 * @param orden  numero de atencion del dia
	 */
	public Atencion(String codigo, String fecha, int orden) {
		this.codigo = codigo;
		this.fecha = fecha;
		this.orden = orden;
	}

	/** @return el codigo del estudiante */
	public String getCodigo() {
		return codigo;
	}

	/** @return la fecha de la atencion */
	public String getFecha() {
		return fecha;
	}

	/** @return el numero de atencion del dia */
	public int getOrden() {
		return orden;
	}
}
