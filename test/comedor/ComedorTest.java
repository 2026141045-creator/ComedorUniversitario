package comedor;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ComedorTest {

	private Comedor comedor;

	@BeforeEach
	void preparar() {
		comedor = new Comedor(2);
		comedor.registrar("001", "Zoe", false);
		comedor.registrar("002", "Ana", false);
		comedor.registrar("003", "Luis", true);
	}

	@Test
	void noAceptaCodigoRepetido() {
		assertFalse(comedor.registrar("001", "Otro", false));
	}

	@Test
	void atiendePrimeroAlPreferencial() {
		comedor.hacerCola("001");
		comedor.hacerCola("003");
		assertEquals("Luis", comedor.atender().getNombre());
		assertEquals("Zoe", comedor.atender().getNombre());
	}

	@Test
	void unaSolaRacionPorDia() {
		comedor.hacerCola("001");
		comedor.atender();
		assertEquals("Ya recibio su racion hoy", comedor.hacerCola("001"));
	}

	@Test
	void noAtiendeSinRaciones() {
		comedor.hacerCola("001");
		comedor.hacerCola("002");
		comedor.hacerCola("003");
		comedor.atender();
		comedor.atender();
		assertNull(comedor.atender());
		assertEquals(1, comedor.enCola());
	}

	@Test
	void anularDevuelveLaRacion() {
		comedor.hacerCola("002");
		comedor.atender();
		assertEquals("002", comedor.anularUltima());
		assertEquals(2, comedor.racionesDisponibles());
	}

	@Test
	void ordenaPorNombre() {
		assertEquals("Ana", comedor.ordenadosPorNombre().get(0).getNombre());
		assertEquals("Zoe", comedor.ordenadosPorNombre().get(2).getNombre());
	}

	@Test
	void guardaYCargaDesdeFicheros(@TempDir Path carpeta) throws IOException {
		comedor.hacerCola("001");
		comedor.atender();
		Archivo archivo = new Archivo(carpeta, LocalDate.of(2026, 12, 28));
		archivo.guardar(comedor);

		Comedor otro = new Comedor(2);
		archivo.cargar(otro);
		assertEquals("Ana", otro.buscar("002").getNombre());
		assertEquals(1, otro.racionesDisponibles());
	}
}
