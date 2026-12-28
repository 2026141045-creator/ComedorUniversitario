package comedor;

/** Cola (FIFO) con nodos enlazados: el primero en llegar es el primero en salir. */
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

	/** Agrega un estudiante al final. */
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

	/** Saca al estudiante del frente. Devuelve null si no hay nadie. */
	public Estudiante desencolar() {
		if (estaVacia()) {
			return null;
		}
		Estudiante e = frente.dato;
		frente = frente.siguiente;
		tamanio--;
		return e;
	}

	public boolean contiene(String codigo) {
		for (Nodo n = frente; n != null; n = n.siguiente) {
			if (n.dato.getCodigo().equals(codigo)) {
				return true;
			}
		}
		return false;
	}

	public boolean estaVacia() {
		return tamanio == 0;
	}

	public int tamanio() {
		return tamanio;
	}
}
