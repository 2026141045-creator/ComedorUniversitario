package comedor;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

import javax.swing.*;

/**
 * Interfaz grafica del comedor. Usa las mismas reglas de la clase Comedor.
 *
 * @author Proyecto Comedor Universitario
 */
public class Ventana extends JFrame {

	private final Comedor comedor = new Comedor(100);
	private Archivo archivo;

	private final JTextField txtCodigo = new JTextField();
	private final JTextField txtNombre = new JTextField();
	private final JCheckBox chkPreferencial = new JCheckBox("Preferencial");
	private final JTextArea areaLista = new JTextArea();
	private final JLabel lblEstado = new JLabel();

	/** Construye la ventana y carga los datos guardados. */
	public Ventana() {
		super("Comedor Universitario");
		try {
			archivo = new Archivo(Path.of("datos"), LocalDate.now());
			archivo.cargar(comedor);
		} catch (IOException ex) {
			avisar("No se pudieron cargar los datos");
		}

		// Arriba: datos del estudiante
		JPanel datos = new JPanel(new GridLayout(3, 2, 5, 5));
		datos.add(new JLabel("Codigo:"));
		datos.add(txtCodigo);
		datos.add(new JLabel("Nombre:"));
		datos.add(txtNombre);
		datos.add(chkPreferencial);
		datos.add(lblEstado);

		// Abajo: botones
		JPanel botones = new JPanel(new GridLayout(1, 4, 5, 5));
		JButton btnRegistrar = new JButton("Registrar");
		JButton btnCola = new JButton("Hacer cola");
		JButton btnAtender = new JButton("Atender");
		JButton btnAnular = new JButton("Anular");
		botones.add(btnRegistrar);
		botones.add(btnCola);
		botones.add(btnAtender);
		botones.add(btnAnular);

		btnRegistrar.addActionListener(e -> registrar());
		btnCola.addActionListener(e -> hacerCola());
		btnAtender.addActionListener(e -> atender());
		btnAnular.addActionListener(e -> anular());

		areaLista.setEditable(false);
		setLayout(new BorderLayout(10, 10));
		add(datos, BorderLayout.NORTH);
		add(new JScrollPane(areaLista), BorderLayout.CENTER);
		add(botones, BorderLayout.SOUTH);

		actualizar();
		setSize(520, 420);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}

	private void registrar() {
		boolean ok = comedor.registrar(txtCodigo.getText().trim(), txtNombre.getText().trim(),
				chkPreferencial.isSelected());
		avisar(ok ? "Registrado" : "No se pudo registrar (datos vacios o codigo repetido)");
		if (ok) {
			txtCodigo.setText("");
			txtNombre.setText("");
			chkPreferencial.setSelected(false);
			actualizar();
		}
	}

	private void hacerCola() {
		avisar(comedor.hacerCola(txtCodigo.getText().trim()));
		actualizar();
	}

	private void atender() {
		Estudiante e = comedor.atender();
		avisar(e == null ? "No hay cola o no quedan raciones" : "Atendido: " + e.getNombre());
		actualizar();
	}

	private void anular() {
		String codigo = comedor.anularUltima();
		avisar(codigo == null ? "No hay atenciones" : "Anulada la atencion de " + codigo);
		actualizar();
	}

	/** Refresca la pantalla y guarda en los ficheros. */
	private void actualizar() {
		lblEstado.setText("Raciones: " + comedor.racionesDisponibles() + "   En cola: " + comedor.enCola());
		StringBuilder texto = new StringBuilder();
		for (Estudiante e : comedor.ordenadosPorNombre()) {
			texto.append(e.getCodigo()).append(" - ").append(e.getNombre());
			if (e.isPreferencial()) {
				texto.append(" (preferencial)");
			}
			if (comedor.codigosAtendidos().contains(e.getCodigo())) {
				texto.append("  [ya comio hoy]");
			}
			texto.append('\n');
		}
		areaLista.setText(texto.toString());
		try {
			archivo.guardar(comedor);
		} catch (IOException ex) {
			avisar("No se pudieron guardar los datos");
		}
	}

	private void avisar(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje);
	}

	/**
	 * Abre la interfaz grafica.
	 *
	 * @param args no se usan
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new Ventana().setVisible(true));
	}
}

