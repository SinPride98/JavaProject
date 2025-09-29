/** Package contenente le classi per l'implementazione di Centri Vaccinali */
package CentriVaccinali;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JInternalFrame;
import java.awt.GridBagLayout;
import java.awt.HeadlessException;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import javax.swing.JTextField;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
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

import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.SwingConstants;

import Utility.CVInterface;
import Utility.JTextFieldLimit;

import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Dimension;

/** Classe con la GUI che permette di registrare un centro vaccinale
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class RegistraCentroVaccinale extends JFrame implements Serializable {
	
	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private JTextField textFieldNomCentro;
	private JTextField textFieldNome;
	private JTextField textFieldNumCivico;
	private JTextField textFieldComune;
	private JTextField textFieldSigProv;
	private JTextField textFieldCap;
	private JLabel lblNome;
	private JLabel lblIndirizzo;
	private JLabel lblQualific;
	private JLabel lblNomeIndirizzo;
	private JLabel lblNumCivico;
	private JLabel lblComune;
	private JLabel lblSigProvincia;
	private JLabel lblCap;
	private JLabel lblTipologia;
	private JLabel lblError;
	private JRadioButton rdbtnVia;
	private JRadioButton rdbtnViale;
	private JRadioButton rdbtnPiazza;
	private ButtonGroup bg;
	private JComboBox comboBox;
	private JButton btnReg;
	private JButton btnBack;
	private CentriVaccinali cv;
	private static final int WIDTH = 850;
	private static final int HEIGHT = 600;

	/** Costruttore della classe */
	public RegistraCentroVaccinale() {
		super("Registra il centro vaccinale");
		getContentPane().setFont(fMaker(25));
		getContentPane().setForeground(Color.BLACK);
		getContentPane().setBackground(new Color(50, 120, 130));
		setSize(WIDTH, HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);

		/** Creazione del GridBagLayout per inserire i componenti grafici */
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 20, 150, 350, 150, 20 };
		gridBagLayout.rowHeights = new int[] { 20, 0, 50, 0, 50, 20 };
		gridBagLayout.columnWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 0.0 };
		gridBagLayout.rowWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Creazione del button group per raggruppare i radiobutton */
		bg = new ButtonGroup();

		/** Creazione della label per il nome del centro vaccinale */
		lblNome = new JLabel("Nome del centro vaccinale:");
		lblNome.setFont(fMaker(12));
		lblNome.setForeground(Color.BLACK);
		lblNome.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblNome, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 1, 1, 1));

		/** Creazione della textfield del nome del centro vaccinale */
		textFieldNomCentro = new JTextField("");
		textFieldNomCentro.setForeground(Color.BLACK);
		textFieldNomCentro.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldNomCentro.setColumns(10);
		getContentPane().add(textFieldNomCentro, gbVin(0, 0, 5, 0, GridBagConstraints.HORIZONTAL, 2, 1, 2, 1));

		/** Creazione del label indirizzo riferito alle informazioni nel pannello */
		lblIndirizzo = new JLabel("Indirizzo del centro vaccinale:");
		lblIndirizzo.setFont(fMaker(12));
		lblIndirizzo.setForeground(Color.BLACK);
		lblIndirizzo.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblIndirizzo, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 2, 1, 1));

		/** Creazione del jpanel contenente le informazioni del'indirizzo: raggruppa i
		 * componenti fino alla riga 270
		 */
		JPanel panel = new JPanel();
		panel.setBackground(new Color(50, 120, 130));
		GridBagConstraints gbc_panel = new GridBagConstraints();
		getContentPane().add(panel, gbVin(0, 0, 5, 0, GridBagConstraints.HORIZONTAL, 2, 2, 2, 1));
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[] { 105, 114, 118, 91 };
		gbl_panel.rowHeights = new int[] { (WIDTH / 3) / 6, 0, (WIDTH / 3) / 6, (WIDTH / 3) / 6, (WIDTH / 3) / 6,
				(WIDTH / 3) / 6, (WIDTH / 3) / 6 };
		gbl_panel.columnWeights = new double[] { 0.0, 0.0, 0.0, 0.0 };
		gbl_panel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
		panel.setLayout(gbl_panel);

		/** Creazione del label qualificatore */
		lblQualific = new JLabel("Qualificatore:");
		lblQualific.setFont(fMaker(12));
		lblQualific.setForeground(Color.BLACK);
		lblQualific.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblQualific, gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 1, 1, 1, 1));

		/** Creazione del label nome dell'indirizzo */
		lblNomeIndirizzo = new JLabel("Nome:");
		lblNomeIndirizzo.setFont(fMaker(12));
		lblNomeIndirizzo.setForeground(Color.BLACK);
		lblNomeIndirizzo.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblNomeIndirizzo, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 1, 1, 1));

		/** Creazione del label del numero civico */
		lblNumCivico = new JLabel("Numero civico:");
		lblNumCivico.setFont(fMaker(12));
		lblNumCivico.setForeground(Color.BLACK);
		lblNumCivico.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblNumCivico, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 3, 1, 1, 1));

		/** Creazione del label del comune */
		lblComune = new JLabel("Comune:");
		lblComune.setFont(fMaker(12));
		lblComune.setForeground(Color.BLACK);
		lblComune.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblComune, gbVin(0, 0, 5, 0, GridBagConstraints.HORIZONTAL, 4, 1, 1, 1));

		/** Creazione radiobutton per selezionare la via, già selezionata di default */
		rdbtnVia = new JRadioButton("Via");
		rdbtnVia.setFont(fMaker(12));
		rdbtnVia.setForeground(Color.BLACK);
		rdbtnVia.setHorizontalAlignment(SwingConstants.CENTER);
		rdbtnVia.setBackground(Color.LIGHT_GRAY);
		rdbtnVia.setSelected(true);
		rdbtnVia.setActionCommand("Via");
		panel.add(rdbtnVia, gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 1, 3, 1, 1));
		bg.add(rdbtnVia);

		/** Creazione della textfield del nome della via */
		textFieldNome = new JTextField("");
		textFieldNome.setForeground(Color.BLACK);
		textFieldNome.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldNome.setColumns(10);
		panel.add(textFieldNome, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 3, 1, 3));

		/** Creazione della textfield del numero civico */
		textFieldNumCivico = new JTextField("");
		textFieldNumCivico.setForeground(Color.BLACK);
		textFieldNumCivico.setDocument(new JTextFieldLimit(5));
		textFieldNumCivico.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldNumCivico.setColumns(10);
		panel.add(textFieldNumCivico, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 3, 3, 1, 3));

		/** Keylistener per la digitazione di soli numeri per il numero civico */
		textFieldNumCivico.addKeyListener(new KeyAdapter() {
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione della textfield per il comune */
		textFieldComune = new JTextField("");
		textFieldComune.setForeground(Color.BLACK);
		textFieldComune.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldComune.setColumns(10);
		panel.add(textFieldComune, gbVin(0, 0, 5, 0, GridBagConstraints.HORIZONTAL, 4, 3, 1, 3));

		/** Creazione del radiobutton per selezionalre il viale */
		rdbtnViale = new JRadioButton("Viale");
		rdbtnViale.setFont(fMaker(12));
		rdbtnViale.setForeground(Color.BLACK);
		rdbtnViale.setHorizontalAlignment(SwingConstants.CENTER);
		rdbtnViale.setBackground(Color.LIGHT_GRAY);
		rdbtnViale.setActionCommand("Viale");
		panel.add(rdbtnViale, gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 1, 4, 1, 1));
		bg.add(rdbtnViale);

		/** Creazione del radiobutton per selezionare piazza */
		rdbtnPiazza = new JRadioButton("Piazza");
		rdbtnPiazza.setFont(fMaker(12));
		rdbtnPiazza.setForeground(Color.BLACK);
		rdbtnPiazza.setHorizontalAlignment(SwingConstants.CENTER);
		rdbtnPiazza.setBackground(Color.LIGHT_GRAY);
		rdbtnPiazza.setActionCommand("Piazza");
		panel.add(rdbtnPiazza, gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 1, 5, 1, 1));
		bg.add(rdbtnPiazza);

		/** Creazione del label sigla della provincia */
		lblSigProvincia = new JLabel("Sigla Provincia:");
		lblSigProvincia.setFont(fMaker(12));
		lblSigProvincia.setForeground(Color.BLACK);
		lblSigProvincia.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblSigProvincia, gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 1, 6, 2, 1));

		/** Creazione del label cap */
		lblCap = new JLabel("Cap:");
		lblCap.setFont(fMaker(12));
		lblCap.setForeground(Color.BLACK);
		lblCap.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblCap, gbVin(0, 0, 5, 0, GridBagConstraints.BOTH, 3, 6, 2, 1));

		/** Creazione della textfield per la sigla della provincia */
		textFieldSigProv = new JTextField("");
		textFieldSigProv.setForeground(Color.BLACK);
		textFieldSigProv.setDocument(new JTextFieldLimit(2));
		textFieldSigProv.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldSigProv.setColumns(10);
		panel.add(textFieldSigProv, gbVin(0, 10, 0, 10, GridBagConstraints.HORIZONTAL, 1, 7, 2, 1));

		/** Creazione della textfield per il cap */
		textFieldCap = new JTextField("");
		textFieldCap.setForeground(Color.BLACK);
		textFieldCap.setDocument(new JTextFieldLimit(5));
		textFieldCap.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(textFieldCap, gbVin(0, 10, 0, 10, GridBagConstraints.HORIZONTAL, 3, 7, 2, 1));
		textFieldCap.setColumns(10);

		/** keylistener per la digitazione di soli numeri per il cap */
		textFieldCap.addKeyListener(new KeyAdapter() {
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione del label per la tipologia */
		lblTipologia = new JLabel("Tipologia:");
		lblTipologia.setFont(fMaker(12));
		lblTipologia.setForeground(Color.BLACK);
		lblTipologia.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblTipologia, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 3, 1, 1));

		/** Creazione della combobox delle tipologie */
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "Ospedaliero", "Aziendale", "Hub" }));
		comboBox.setFont(fMaker(12));
		comboBox.setForeground(Color.BLACK);
		getContentPane().add(comboBox, gbVin(0, 0, 5, 0, GridBagConstraints.HORIZONTAL, 2, 3, 2, 1));

		/** Creazione del bottone per tornare alla finestra precedente */
		btnBack = new JButton("Torna indietro");
		btnBack.setFont(fMaker(12));
		btnBack.setForeground(Color.BLACK);
		btnBack.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnBack, gbVin(0, 0, 0, 5, GridBagConstraints.HORIZONTAL, 1, 4, 1, 1));
		btnBack.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di CentriVaccinali e chiude la finestra di
			 * RegistraCentroVaccinale
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				cv = new CentriVaccinali();
				cv.setVisible(true);
				dispose();
			}
		});

		/** Creazione del bottone per registrare */
		btnReg = new JButton("Effettua registrazione");
		btnReg.setFont(fMaker(12));
		btnReg.setForeground(Color.BLACK);
		btnReg.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnReg, gbVin(0, 0, 0, 5, 0, 2, 4, 1, 1));
		btnReg.addActionListener(new ActionListener() {
			@Override
			/**Evento che richiama il metodo textControl(). Finisce 
			 * con la scrittura nel database di un centro vaccinale 
			 * @param <e>, evento click del bottone
			 * @throws <RemoteException>, una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento */
			public void actionPerformed(ActionEvent e) {
				if (textControl()) {
					lblError.setText("Mancano alcuni campi");
				} else {
					try {
						Registry registry = LocateRegistry.getRegistry(Client.ips, 6000);
						CVInterface cvi = (CVInterface) registry.lookup("MyServer");
						if (!cvi.controllDB(bg, textFieldNome, textFieldNumCivico, textFieldNomCentro)) {
							cvi.insertIntoCV(bg, textFieldNome, textFieldNumCivico, textFieldNomCentro, textFieldCap,
									comboBox, textFieldComune, textFieldSigProv);
							setZero();
							lblError.setText(" ");
							if (lblError.getText() == " ") {
								JOptionPane.showMessageDialog(null, "Registrazione effettuata", "",
										JOptionPane.INFORMATION_MESSAGE);
							}
						} else
							lblError.setText("Centro gia' esistente");
					} catch (RemoteException | NotBoundException e1) {
						System.out.println("error: "+e1);
					}

				}
			}
		});

		/** Creazione del label per i messaggi d'errore */
		lblError = new JLabel("");
		lblError.setFont(fMaker(12));
		lblError.setForeground(new Color(204, 0, 0));
		getContentPane().add(lblError, gbVin(0, 0, 0, 5, GridBagConstraints.HORIZONTAL, 3, 4, 1, 1));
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
		if ((textFieldNomCentro.getText().length() == 0) || (textFieldNome.getText().length() == 0)
				|| (textFieldNumCivico.getText().length() == 0) || (textFieldComune.getText().length() == 0)
				|| (textFieldSigProv.getText().length() == 0) || (textFieldCap.getText().length() == 0)) {
			return true;
		}
		return false;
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
			int gridw, int gridh) {
		GridBagConstraints gb = new GridBagConstraints();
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
		textFieldNome.setText("");
		textFieldNumCivico.setText("");
		textFieldComune.setText("");
		textFieldSigProv.setText("");
		textFieldCap.setText("");
	}
}