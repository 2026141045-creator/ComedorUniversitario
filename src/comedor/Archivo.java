package comedor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;

/**
 * Guarda y carga la informacion en la base de datos de objetos NeoDatis.
 *
 * @author Proyecto Comedor Universitario
 */
public class Archivo {

	private final String baseDatos;
	private final String fecha;

	/**
	 * Prepara la base de datos.
	 *
	 * @param carpeta carpeta donde se guarda
	 * @param fecha   dia de las atenciones
	 * @throws IOException si no se puede crear la carpeta
	 */
	public Archivo(Path carpeta, LocalDate fecha) throws IOException {
		Files.createDirectories(carpeta);
		this.baseDatos = carpeta.resolve("comedor.odb").toString();
		this.fecha = fecha.toString();
	}

	/**
	 * Guarda los estudiantes y las atenciones del dia.
	 *
	 * @param comedor comedor con los datos
	 * @throws IOException si falla la base de datos
	 */
	public void guardar(Comedor comedor) throws IOException {
		try {
			ODB odb = ODBFactory.open(baseDatos);
			try {
				// Borra lo anterior para no duplicar
				for (Estudiante e : listar(odb, Estudiante.class)) {
					odb.delete(e);
				}
				for (Atencion a : listar(odb, Atencion.class)) {
					if (a.getFecha().equals(fecha)) {
						odb.delete(a);
					}
				}
				// Guarda los objetos actuales
				for (Estudiante e : comedor.todos()) {
					odb.store(e);
				}
				int orden = 0;
				for (String codigo : comedor.codigosAtendidos()) {
					odb.store(new Atencion(codigo, fecha, orden++));
				}
			} finally {
				odb.close();
			}
		} catch (Exception ex) {
			throw new IOException("Error en NeoDatis", ex);
		}
	}

	/**
	 * Carga los datos guardados.
	 *
	 * @param comedor comedor que se llenara
	 * @throws IOException si falla la base de datos
	 */
	public void cargar(Comedor comedor) throws IOException {
		try {
			ODB odb = ODBFactory.open(baseDatos);
			try {
				for (Estudiante e : listar(odb, Estudiante.class)) {
					comedor.registrar(e.getCodigo(), e.getNombre(), e.isPreferencial());
				}
				List<Atencion> atenciones = listar(odb, Atencion.class);
				atenciones.sort(Comparator.comparingInt(Atencion::getOrden));
				for (Atencion a : atenciones) {
					if (a.getFecha().equals(fecha)) {
						comedor.cargarAtendido(a.getCodigo());
					}
				}
			} finally {
				odb.close();
			}
		} catch (Exception ex) {
			throw new IOException("Error en NeoDatis", ex);
		}
	}

	/** Copia a una lista todos los objetos de una clase guardados en la base. */
	private <T> List<T> listar(ODB odb, Class<T> clase) throws Exception {
		List<T> lista = new ArrayList<>();
		for (Object objeto : odb.getObjects(clase)) {
			lista.add(clase.cast(objeto));
		}
		return lista;
	}
}
