package comedor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Reglas del comedor. No pide datos ni imprime, por eso se puede probar. */
public class Comedor {

	private final int racionesDelDia;
	private final Map<String, Estudiante> estudiantes = new HashMap<>(); // tabla hash
	private final Cola colaPreferencial = new Cola();
	private final Cola colaNormal = new Cola();
	private final Pila atendidos = new Pila(); // codigos atendidos hoy

	public Comedor(int racionesDelDia) {
		this.racionesDelDia = racionesDelDia;
	}

	/** Registra un estudiante. Falla si hay datos vacios o el codigo ya existe. */
	public boolean registrar(String codigo, String nombre, boolean preferencial) {
		if (codigo.isBlank() || nombre.isBlank() || codigo.contains(";") || nombre.contains(";")
				|| estudiantes.containsKey(codigo)) {
			return false;
		}
		estudiantes.put(codigo, new Estudiante(codigo, nombre, preferencial));
		return true;
	}

	/** Busqueda directa por codigo. */
	public Estudiante buscar(String codigo) {
		return estudiantes.get(codigo);
	}

	/** Pone a un estudiante en la cola y devuelve un mensaje. */
	public String hacerCola(String codigo) {
		Estudiante e = buscar(codigo);
		if (e == null) {
			return "No registrado";
		}
		if (atendidos.contiene(codigo)) {
			return "Ya recibio su racion hoy";
		}
		if (colaPreferencial.contiene(codigo) || colaNormal.contiene(codigo)) {
			return "Ya esta en la cola";
		}
		if (e.isPreferencial()) {
			colaPreferencial.encolar(e);
		} else {
			colaNormal.encolar(e);
		}
		return "Agregado a la cola";
	}

	/** Atiende primero a los preferenciales. Devuelve null si no se puede. */
	public Estudiante atender() {
		if (racionesDisponibles() == 0) {
			return null;
		}
		Estudiante e = colaPreferencial.estaVacia() ? colaNormal.desencolar() : colaPreferencial.desencolar();
		if (e != null) {
			atendidos.apilar(e.getCodigo());
		}
		return e;
	}

	/** Deshace la ultima atencion y devuelve el codigo anulado (o null). */
	public String anularUltima() {
		return atendidos.desapilar();
	}

	public int racionesDisponibles() {
		return racionesDelDia - atendidos.tamanio();
	}

	public int enCola() {
		return colaPreferencial.tamanio() + colaNormal.tamanio();
	}

	public List<String> codigosAtendidos() {
		return atendidos.aLista();
	}

	/** Recupera una atencion guardada en el fichero de hoy. */
	public void cargarAtendido(String codigo) {
		if (!atendidos.contiene(codigo)) {
			atendidos.apilar(codigo);
		}
	}

	public List<Estudiante> todos() {
		return new ArrayList<>(estudiantes.values());
	}

	/** Lista ordenada por nombre con el metodo burbuja, O(n^2). */
	public List<Estudiante> ordenadosPorNombre() {
		List<Estudiante> lista = todos();
		for (int i = 0; i < lista.size() - 1; i++) {
			for (int j = 0; j < lista.size() - 1 - i; j++) {
				if (lista.get(j).getNombre().compareToIgnoreCase(lista.get(j + 1).getNombre()) > 0) {
					Estudiante temp = lista.get(j);
					lista.set(j, lista.get(j + 1));
					lista.set(j + 1, temp);
				}
			}
		}
		return lista;
	}
}
