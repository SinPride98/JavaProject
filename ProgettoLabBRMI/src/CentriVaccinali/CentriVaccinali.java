/** Package contenente le classi per l'implementazione di Centri Vaccinali */
package CentriVaccinali;

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.awt.event.ActionEvent;

/** La classe con la GUI principale dei Centri Vaccinali
 * @author Daniele Mairani
 */
public class CentriVaccinali extends JFrame implements Serializable {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private JLabel lblimg;
	private ImageIcon img1;
	private JButton btnRegistraCentro;
	private JButton btnRegistraVaccinato;
	private RegistraCentroVaccinale rcv;
	private RegistraVaccinato rv;
	private static final int WIDTH = 650;
	private static final int HEIGHT = 550;

	/** Costruttore della classe */
	public CentriVaccinali() {
		super("Centri Vaccinali");
		getContentPane().setBackground(new Color(50, 120, 130));
		setSize(WIDTH, HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);

		/** Creazione del GridBagLayout per inserire i componenti grafici */
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 70 };
		gridBagLayout.rowHeights = new int[] { 80, 80, 80 };
		gridBagLayout.columnWeights = new double[] { 1.0 };
		gridBagLayout.rowWeights = new double[] { 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Inserimento dell'immagine */
		img1 = new ImageIcon(getClass().getResource("/Resources/vaccino.jpg"));
		lblimg = new JLabel("");
		lblimg.setIcon(img1);
		lblimg.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblimg, gbVin(0, 0, 5, 0, 0, 0, 0, 1, 1, GridBagConstraints.CENTER));

		/** Creazione del bottone per registrare il centro vaccinale */
		btnRegistraCentro = new JButton("Registra un nuovo centro vaccinale");
		btnRegistraCentro.setFont(fMaker(15));
		btnRegistraCentro.setForeground(Color.BLACK);
		btnRegistraCentro.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnRegistraCentro, gbVin(0, 0, 5, 0, 0, 0, 1, 1, 1, GridBagConstraints.CENTER));
		btnRegistraCentro.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di RegistraCentroVaccinale e chiude la
			 * finestra di CentriVaccinali
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				rcv = new RegistraCentroVaccinale();
				rcv.setVisible(true);
				dispose();
			}
		});

		/** Creazione del bottone per registrare il vaccinato */
		btnRegistraVaccinato = new JButton("Registra il cittadino vaccinato");
		btnRegistraVaccinato.setFont(fMaker(15));
		btnRegistraVaccinato.setForeground(Color.BLACK);
		btnRegistraVaccinato.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnRegistraVaccinato, gbVin(0, 0, 0, 0, 0, 0, 2, 1, 1, GridBagConstraints.NORTH));
		btnRegistraVaccinato.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di RegistraVaccinato e chiude la finestra di
			 * CentriVaccinali
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				rv = new RegistraVaccinato();
				rv.setVisible(true);
				dispose();
			}
		});
	}

	/** Metodo per impostare il tipo e la dimensione del carattere
	 * @param size, dimensione del carattere
	 * @return Font, il carattere in stile Arial Black e di dimensione size
	 */
	private Font fMaker(int size) {
		Font f = new Font("Arial black", Font.PLAIN, size);
		return f;
	}

	/** Metodo per disporre i componenti grafici
	 * @param top,    sopra
	 * @param left,   sinistra
	 * @param bottom, sotto
	 * @param right,  destra
	 * @param fill,   riempimento
	 * @param gridx,  posizione per riga
	 * @param gridy,  posizione per colonna
	 * @param gridw,  posizione per larghezza
	 * @param gridh,  posizione per altezza
	 * @param anchor, orientamento dentro la griglia del componente grafico associato
	 * @return gb, vincoli per orientare graficamente i componenti della GUI
	 */
	private GridBagConstraints gbVin(int top, int left, int bottom, int right, int fill, int gridx, int gridy,
			int gridw, int gridh, int anchor) {
		GridBagConstraints gb = new GridBagConstraints();
		gb.insets = new Insets(top, left, bottom, right);
		gb.gridx = gridx;
		gb.gridy = gridy;
		gb.fill = fill;
		gb.gridwidth = gridw;
		gb.gridheight = gridh;
		gb.anchor = anchor;
		return gb;
	}
}