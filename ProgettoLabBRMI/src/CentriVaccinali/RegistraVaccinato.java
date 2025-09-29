/** Package contenente le classi per l'implementazione di Centri Vaccinali */
package CentriVaccinali;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import com.toedter.calendar.JDateChooser;

import Utility.CVInterface;
import Utility.JTextFieldLimit;

/** Classe con la GUI che permette di registrare un vaccinato
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class RegistraVaccinato extends JFrame implements Serializable {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private JLabel lblNomeCentro;
	private JLabel lblNome;
	private JLabel lblCognome;
	private JLabel lblCodFisc;
	private JLabel lblDataSomVac;
	private JLabel lblVacSom;
	private JLabel lblError;
	private JTextField textFieldNomCentro;
	private JTextField textNome;
	private JTextField textCognome;
	private JTextField textFieldCodFisc;
	private JComboBox comboBox;
	private JButton btnRegistra;
	private JButton btnBack;
	private JDateChooser dateChooser;
	private CentriVaccinali cv;
	private static final int WIDTH = 800;
	private static final int HEIGHT = 600;

	/** Costruttore della classe */
	public RegistraVaccinato() {
		super("Registra il cittadino vaccinato");
		getContentPane().setForeground(Color.BLACK);
		getContentPane().setBackground(new Color(50, 120, 130));
		setSize(WIDTH, HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);

		/** Creazione del GridBagLayout per inserire i componenti grafici */
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 0, 80, 120, 80, 30 };
		gridBagLayout.rowHeights = new int[] { 50, 50, 50, 10, 30, 50 };
		gridBagLayout.columnWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 0.0 };
		gridBagLayout.rowWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Creazione del label nome per il centro vaccinale */
		lblNomeCentro = new JLabel("Nome del centro vaccinale:");
		lblNomeCentro.setFont(fMaker(12));
		lblNomeCentro.setForeground(Color.BLACK);
		lblNomeCentro.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblNomeCentro, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 0, 0, 1, 1));

		/** Creazione della textfield nome del centro vaccinale */
		textFieldNomCentro = new JTextField();
		textFieldNomCentro.setForeground(Color.BLACK);
		textFieldNomCentro.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldNomCentro.setColumns(10);
		getContentPane().add(textFieldNomCentro, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 0, 3, 1));

		/** Creazione del label nome per il vaccinato */
		lblNome = new JLabel("Nome:");
		lblNome.setForeground(Color.BLACK);
		lblNome.setHorizontalAlignment(SwingConstants.CENTER);
		lblNome.setFont(fMaker(12));
		getContentPane().add(lblNome, gbVin(0, 0, 5, 5, 0, 0, 1, 1, 1));

		/** Creazione della textfield nome del vaccinato */
		textNome = new JTextField();
		textNome.setForeground(Color.BLACK);
		textNome.setHorizontalAlignment(SwingConstants.CENTER);
		textNome.setColumns(10);
		getContentPane().add(textNome, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 1, 1, 1));

		/** Creazione del label per il cognome */
		lblCognome = new JLabel("Cognome:");
		lblCognome.setForeground(Color.BLACK);
		lblCognome.setFont(fMaker(12));
		lblCognome.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblCognome, gbVin(0, 0, 5, 5, 0, 2, 1, 1, 1));

		/** Creazione della textfield cognome */
		textCognome = new JTextField();
		textCognome.setForeground(Color.BLACK);
		textCognome.setHorizontalAlignment(SwingConstants.CENTER);
		textCognome.setColumns(10);
		getContentPane().add(textCognome, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 3, 1, 1, 1));

		/** Creazione del label per il codice fiscale */
		lblCodFisc = new JLabel("Codice fiscale:");
		lblCodFisc.setForeground(Color.BLACK);
		lblCodFisc.setFont(fMaker(12));
		lblCodFisc.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblCodFisc, gbVin(0, 0, 5, 5, 0, 0, 2, 2, 1));

		/** Creazione della textfield per il codice fiscale */
		textFieldCodFisc = new JTextField();
		textFieldCodFisc.setForeground(Color.BLACK);
		textFieldCodFisc.setDocument(new JTextFieldLimit(16));
		textFieldCodFisc.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldCodFisc.setColumns(10);
		getContentPane().add(textFieldCodFisc, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 2, 2, 1));

		/** Creazione della label per la data della somministrazione del vaccino */
		lblDataSomVac = new JLabel("Data Somministrazine Vaccino:");
		lblDataSomVac.setForeground(Color.BLACK);
		lblDataSomVac.setFont(fMaker(12));
		lblDataSomVac.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblDataSomVac, gbVin(0, 0, 5, 5, 0, 0, 3, 2, 1));

		/** Creazione di un date chooser dalla libreria jcalendar, per scegliere la data
		 * di somministrazione del vaccino
		 */
		dateChooser = new JDateChooser();
		dateChooser.setForeground(Color.BLACK);
		getContentPane().add(dateChooser, gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 2, 3, 2, 1));

		/** Creazione del label per il vaccino */
		lblVacSom = new JLabel("Vaccino somministrato:");
		lblVacSom.setForeground(Color.BLACK);
		lblVacSom.setFont(fMaker(12));
		lblVacSom.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblVacSom, gbVin(0, 0, 5, 5, 0, 0, 4, 2, 1));

		/** Creazione della combobox per il vaccino */
		comboBox = new JComboBox();
		comboBox.setForeground(Color.BLACK);
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "Pfizer", "AstraZeneca", "Moderna", "J&J" }));
		comboBox.setFont(fMaker(12));
		getContentPane().add(comboBox, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 4, 2, 1));

		/** Creazione del bottone per tornare alla finestra precedente */
		btnBack = new JButton("Torna indietro");
		btnBack.setForeground(Color.BLACK);
		btnBack.setFont(fMaker(12));
		btnBack.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnBack, gbVin(0, 0, 0, 5, 0, 0, 5, 1, 1));
		btnBack.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di CentriVaccinali e chiude la finestra di
			 * RegistraVaccinato
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				cv = new CentriVaccinali();
				cv.setVisible(true);
				dispose();
			}
		});

		/** Creazione del bottone per la registrazione */
		btnRegistra = new JButton("Effettua registrazione");
		btnRegistra.setForeground(Color.BLACK);
		btnRegistra.setFont(fMaker(12));
		btnRegistra.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnRegistra, gbVin(0, 0, 0, 5, 0, 1, 5, 2, 1));
		btnRegistra.addActionListener(new ActionListener() {
			@Override
			/** Evento che controlla se il nome del centro esiste e richiama il metodo
			 * textControl() e richiamo del metodo validateCF() per la validità del codice
			 * fiscale. Finisce con la scrittura nel database di un vaccinato 
			 * @param <e>, evento click del bottone
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento */
			public void actionPerformed(ActionEvent e) {
				try {
					if (!textControl()) {
						if (validateCF(textFieldCodFisc.getText())) {
							Registry registry;

							registry = LocateRegistry.getRegistry(Client.ips, 6000);

							CVInterface cvi = (CVInterface) registry.lookup("MyServer");
							if (cvi.controllNomeCentroDB(textFieldNomCentro)) {
								if (!cvi.controllVaccinatoDB(textFieldCodFisc, textNome, textCognome)) {
									cvi.insertIntoVacc(textFieldNomCentro, textNome, textCognome, textFieldCodFisc,
											dateChooser.getDate(), comboBox);
									setZero();
									lblError.setText(" ");
									if (lblError.getText() == " ") {
										JOptionPane
												.showMessageDialog(null,
														"Registrazione effettuata con ID Vaccinato: " + cvi.lastId()
																+ ". Ricordarsi dell ID",
														"", JOptionPane.INFORMATION_MESSAGE);
									}
								} else
									lblError.setText("Vaccinato gia' registrato");
							} else
								lblError.setText("Centro Insesistente");
						} else
							lblError.setText("Codice Fiscale non valido");
					} else {
						lblError.setText("Mancano alcuni campi");
					}
				} catch (RemoteException | NotBoundException e1) {
					// TODO Auto-generated catch block
					System.out.println("error: "+e1);
				}
			}

		});

		/** Creazione del label per i messaggi d'errore */
		lblError = new JLabel("");
		lblError.setFont(fMaker(12));
		lblError.setForeground(new Color(204, 0, 0));
		getContentPane().add(lblError, gbVin(0, 0, 0, 5, 0, 3, 5, 1, 1));
	}

	/** Metodo per impostare il tipo e la dimensione del carattere
	 * @param size, dimensione del carattere
	 * @return Font, il carattere in stile Arial Black e di dimensione size
	 */
	private Font fMaker(int size) {
		Font f = new Font("Arial black", Font.PLAIN, size);
		return f;
	}

	/** Metodo per la verifica di tutti i campi non vuoti
	 * @return true, se esiste almeno un campo vuoto
	 * @return false, se tutti i campi sono pieni
	 */
	private boolean textControl() {
		Date date = dateChooser.getDate();
		if ((textFieldNomCentro.getText().length() == 0) || (textNome.getText().length() == 0)
				|| (textCognome.getText().length() == 0) || (textFieldCodFisc.getText().length() == 0)
				|| (date == null)) {
			return true;
		}
		return false;
	}

	/** Metodo per la verifica di un codice fiscale valido
	 * @param cf, cioè la stringa contenente il codice fiscale
	 * @return false, se non corrisponde ad un codice fiscale
	 * @return true, se corrisponde ad un codice fiscale
	 */
	private boolean validateCF(String cf) {
		if (!cf.matches("^[0-9A-Z]{16}$"))
			return false;
		int s = 0;
		String even_map = "BAFHJNPRTVCESULDGIMOQKWZYX";
		for (int i = 0; i < 15; i++) {
			int c = cf.charAt(i);
			int n;
			if ('0' <= c && c <= '9')
				n = c - '0';
			else
				n = c - 'A';
			if ((i & 1) == 0)
				n = even_map.charAt(n) - 'A';
			s += n;
		}
		if (s % 26 + 'A' != cf.charAt(15))
			return false;
		return true;
	}

	/** Metodo per disporre i componenti grafici
	 * @param top,    sopra
	 * @param left,   sinistra
	 * @param bottom, sotto
	 * @param right,  destra
	 * @param fill,   riempimento
	 * @param gridx,  posizione per riga
	 * @param gridy,  posizione per colonna
	 * @param gridw,  posizione per profondità
	 * @param gridh,  posizione per altezza
	 * @param anchor, orientamento dentro la griglia del componente grafico associato
	 * @return gb, vincoli per orientare graficamente i componenti della GUI
	 */
	private GridBagConstraints gbVin(int top, int left, int bottom, int right, int fill, int gridx, int gridy,
			int gridw, int gridh) {
		GridBagConstraints gb = new GridBagConstraints();
		gb.anchor = GridBagConstraints.CENTER;
		gb.insets = new Insets(top, left, bottom, right);
		gb.gridx = gridx;
		gb.gridy = gridy;
		gb.fill = fill;
		gb.gridwidth = gridw;
		gb.gridheight = gridh;
		return gb;
	}

	/** Metodo privato per settare tutti i campi vuoti dopo l'invio */
	private void setZero() {
		textFieldNomCentro.setText("");
		textNome.setText("");
		textCognome.setText("");
		textFieldCodFisc.setText("");
	}
}