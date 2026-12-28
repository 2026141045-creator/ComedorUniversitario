package comedor;

import java.util.ArrayList;
import java.util.List;

/** Pila (LIFO): el ultimo en entrar es el primero en salir. */
public class Pila {

	private final List<String> elementos = new ArrayList<>();

	public void apilar(String dato) {
		elementos.add(dato);
	}

	/** Saca el ultimo dato. Devuelve null si esta vacia. */
	public String desapilar() {
		if (estaVacia()) {
			return null;
		}
		return elementos.remove(elementos.size() - 1);
	}

	public boolean contiene(String dato) {
		return elementos.contains(dato);
	}

	public boolean estaVacia() {
		return elementos.isEmpty();
	}

	public int tamanio() {
		return elementos.size();
	}

	/** Copia del contenido, del mas antiguo al mas nuevo. */
	public List<String> aLista() {
		return new ArrayList<>(elementos);
	}
}
