package comedor;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Menu principal del sistema.
 *
 * @author Proyecto Comedor Universitario
 */
public class Main {

	/**
	 * Inicia el menu en consola.
	 *
	 * @param args no se usan
	 * @throws IOException si fallan los ficheros
	 */
	public static void main(String[] args) throws IOException {
		Scanner teclado = new Scanner(System.in);
		Comedor comedor = new Comedor(100);
		Archivo archivo = new Archivo(Path.of("datos"), LocalDate.now());
		archivo.cargar(comedor);

		String opcion;
		do {
			System.out.println("\n=== COMEDOR UNIVERSITARIO ===");
			System.out.println("Raciones: " + comedor.racionesDisponibles() + " | En cola: " + comedor.enCola());
			System.out.println("1. Registrar estudiante");
			System.out.println("2. Hacer cola");
			System.out.println("3. Atender siguiente");
			System.out.println("4. Anular ultima atencion");
			System.out.println("5. Lista de estudiantes");
			System.out.println("0. Salir");
			System.out.print("Opcion: ");
			opcion = teclado.nextLine().trim();

			switch (opcion) {
			case "1":
				System.out.print("Codigo: ");
				String codigo = teclado.nextLine().trim();
				System.out.print("Nombre: ");
				String nombre = teclado.nextLine().trim();
				System.out.print("Es preferencial? (s/n): ");
				boolean preferencial = teclado.nextLine().trim().equalsIgnoreCase("s");
				System.out.println(comedor.registrar(codigo, nombre, preferencial) ? "Registrado"
						: "No se pudo registrar (datos vacios o codigo repetido)");
				break;
			case "2":
				System.out.print("Codigo: ");
				System.out.println(comedor.hacerCola(teclado.nextLine().trim()));
				break;
			case "3":
				Estudiante e = comedor.atender();
				System.out.println(e == null ? "No hay cola o no quedan raciones" : "Atendido: " + e.getNombre());
				break;
			case "4":
				String anulado = comedor.anularUltima();
				System.out.println(anulado == null ? "No hay atenciones" : "Anulada la atencion de " + anulado);
				break;
			case "5":
				for (Estudiante x : comedor.ordenadosPorNombre()) {
					System.out.println(x.getCodigo() + " - " + x.getNombre() + (x.isPreferencial() ? " (preferencial)" : ""));
				}
				break;
			case "0":
				System.out.println("Datos guardados. Hasta luego.");
				break;
			default:
				System.out.println("Opcion no valida");
			}
			archivo.guardar(comedor);
		} while (!opcion.equals("0"));
	}
}
