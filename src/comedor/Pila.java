package comedor;

import java.util.ArrayList;
import java.util.List;

/**
 * Pila (LIFO): el ultimo en entrar es el primero en salir.
 *
 * @author Proyecto Comedor Universitario
 */
public class Pila {

	private final List<String> elementos = new ArrayList<>();

	/**
	 * Agrega un dato encima de la pila.
	 *
	 * @param dato codigo atendido
	 */
	public void apilar(String dato) {
		elementos.add(dato);
	}

	/**
	 * Saca el ultimo dato agregado.
	 *
	 * @return el dato, o null si la pila esta vacia
	 */
	public String desapilar() {
		if (estaVacia()) {
			return null;
		}
		return elementos.remove(elementos.size() - 1);
	}

	/**
	 * Busca un dato en la pila.
	 *
	 * @param dato dato a buscar
	 * @return true si esta en la pila
	 */
	public boolean contiene(String dato) {
		return elementos.contains(dato);
	}

	/**
	 * Indica si la pila no tiene datos.
	 *
	 * @return true si esta vacia
	 */
	public boolean estaVacia() {
		return elementos.isEmpty();
	}

	/**
	 * Cuenta los datos de la pila.
	 *
	 * @return la cantidad de datos
	 */
	public int tamanio() {
		return elementos.size();
	}

	/**
	 * Copia el contenido, del mas antiguo al mas nuevo.
	 *
	 * @return una lista con los datos
	 */
	public List<String> aLista() {
		return new ArrayList<>(elementos);
	}
}
