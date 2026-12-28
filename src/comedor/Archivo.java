package comedor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Guarda y carga la informacion en ficheros de texto. */
public class Archivo {

	private final Path estudiantes;
	private final Path atenciones;

	public Archivo(Path carpeta, LocalDate fecha) throws IOException {
		Files.createDirectories(carpeta);
		estudiantes = carpeta.resolve("estudiantes.txt");
		atenciones = carpeta.resolve("atenciones-" + fecha + ".txt"); // un fichero por dia
	}

	public void guardar(Comedor comedor) throws IOException {
		List<String> lineas = new ArrayList<>();
		for (Estudiante e : comedor.todos()) {
			lineas.add(e.getCodigo() + ";" + e.getNombre() + ";" + e.isPreferencial());
		}
		Files.write(estudiantes, lineas);
		Files.write(atenciones, comedor.codigosAtendidos());
	}

	public void cargar(Comedor comedor) throws IOException {
		if (Files.exists(estudiantes)) {
			for (String linea : Files.readAllLines(estudiantes)) {
				String[] p = linea.split(";");
				comedor.registrar(p[0], p[1], Boolean.parseBoolean(p[2]));
			}
		}
		if (Files.exists(atenciones)) {
			for (String codigo : Files.readAllLines(atenciones)) {
				comedor.cargarAtendido(codigo);
			}
		}
	}
}
