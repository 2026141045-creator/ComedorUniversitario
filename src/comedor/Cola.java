package comedor;

/**
 * Cola (FIFO) con nodos enlazados: el primero en llegar es el primero en salir.
 *
 * @author Proyecto Comedor Universitario
 */
public class Cola {

	private static class Nodo {
		Estudiante dato;
		Nodo siguiente;

		Nodo(Estudiante dato) {
			this.dato = dato;
		}
	}

	private Nodo frente;
	private Nodo fin;
	private int tamanio;

	/**
	 * Agrega un estudiante al final de la cola.
	 *
	 * @param e estudiante que llega
	 */
	public void encolar(Estudiante e) {
		Nodo nuevo = new Nodo(e);
		if (estaVacia()) {
			frente = nuevo;
		} else {
			fin.siguiente = nuevo;
		}
		fin = nuevo;
		tamanio++;
	}

	/**
	 * Saca al estudiante del frente.
	 *
	 * @return el estudiante atendido, o null si la cola esta vacia
	 */
	public Estudiante desencolar() {
		if (estaVacia()) {
			return null;
		}
		Estudiante e = frente.dato;
		frente = frente.siguiente;
		tamanio--;
		return e;
	}

	/**
	 * Busca un codigo en la cola.
	 *
	 * @param codigo codigo a buscar
	 * @return true si ya esta en la cola
	 */
	public boolean contiene(String codigo) {
		for (Nodo n = frente; n != null; n = n.siguiente) {
			if (n.dato.getCodigo().equals(codigo)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Indica si no hay nadie.
	 *
	 * @return true si la cola esta vacia
	 */
	public boolean estaVacia() {
		return tamanio == 0;
	}

	/**
	 * Cuenta los estudiantes en la cola.
	 *
	 * @return la cantidad de estudiantes
	 */
	public int tamanio() {
		return tamanio;
	}
}
