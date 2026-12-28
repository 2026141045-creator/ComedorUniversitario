package comedor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Reglas del comedor. No pide datos ni imprime, por eso se puede probar.
 *
 * @author Proyecto Comedor Universitario
 */
public class Comedor {

	private final int racionesDelDia;
	private final Map<String, Estudiante> estudiantes = new HashMap<>(); // tabla hash
	private final Cola colaPreferencial = new Cola();
	private final Cola colaNormal = new Cola();
	private final Pila atendidos = new Pila(); // codigos atendidos hoy

	/**
	 * Crea un comedor.
	 *
	 * @param racionesDelDia cantidad de raciones disponibles por dia
	 */
	public Comedor(int racionesDelDia) {
		this.racionesDelDia = racionesDelDia;
	}

	/**
	 * Registra un estudiante nuevo.
	 *
	 * @param codigo codigo unico
	 * @param nombre nombre del estudiante
	 * @param preferencial true si tiene prioridad
	 * @return false si hay datos vacios, contienen punto y coma o el codigo ya existe
	 */
	public boolean registrar(String codigo, String nombre, boolean preferencial) {
		if (codigo.isBlank() || nombre.isBlank() || codigo.contains(";") || nombre.contains(";")
				|| estudiantes.containsKey(codigo)) {
			return false;
		}
		estudiantes.put(codigo, new Estudiante(codigo, nombre, preferencial));
		return true;
	}

	/**
	 * Busca un estudiante en la tabla hash.
	 *
	 * @param codigo codigo del estudiante
	 * @return el estudiante, o null si no existe
	 */
	public Estudiante buscar(String codigo) {
		return estudiantes.get(codigo);
	}

	/**
	 * Pone a un estudiante en la cola que le corresponde.
	 *
	 * @param codigo codigo del estudiante
	 * @return un mensaje con el resultado
	 */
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

	/**
	 * Atiende al siguiente, primero a los preferenciales.
	 *
	 * @return el estudiante atendido, o null si no hay cola o raciones
	 */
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

	/**
	 * Deshace la ultima atencion y devuelve la racion.
	 *
	 * @return el codigo anulado, o null si no habia atenciones
	 */
	public String anularUltima() {
		return atendidos.desapilar();
	}

	/**
	 * Calcula las raciones que quedan.
	 *
	 * @return la cantidad de raciones
	 */
	public int racionesDisponibles() {
		return racionesDelDia - atendidos.tamanio();
	}

	/**
	 * Cuenta a los estudiantes en espera.
	 *
	 * @return el total de las dos colas
	 */
	public int enCola() {
		return colaPreferencial.tamanio() + colaNormal.tamanio();
	}

	/**
	 * Lista los codigos atendidos hoy.
	 *
	 * @return los codigos atendidos
	 */
	public List<String> codigosAtendidos() {
		return atendidos.aLista();
	}

	/**
	 * Recupera una atencion guardada en el fichero.
	 *
	 * @param codigo codigo atendido
	 */
	public void cargarAtendido(String codigo) {
		if (!atendidos.contiene(codigo)) {
			atendidos.apilar(codigo);
		}
	}

	/**
	 * Lista a todos los estudiantes.
	 *
	 * @return los estudiantes registrados
	 */
	public List<Estudiante> todos() {
		return new ArrayList<>(estudiantes.values());
	}

	/**
	 * Ordena por nombre con el metodo burbuja, O(n^2).
	 *
	 * @return la lista ordenada
	 */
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
