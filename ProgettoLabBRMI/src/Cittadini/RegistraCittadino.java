/** Package contenente le classi per l'implementazione di Cittadini */
package Cittadini;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.net.Socket;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JTextField;

import CentriVaccinali.CentriVaccinali;
import Utility.CIInterface;
import Utility.CVInterface;
import Utility.JTextFieldLimit;

import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.SwingConstants;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Classe con la GUI che serve a visualizzare la finestra per registrare un cittadino
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class RegistraCittadino extends JFrame implements Serializable {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private JLabel lblNomCentro;
	private JLabel lblNome;
	private JLabel lblCognome;
	private JLabel lblCodFisc;
	private JLabel lblUser;
	private JLabel lblEmail;
	private CIInterface cii;
	private Registry registry;
	private JLabel lblPassword;
	private JLabel lblId;
	private JLabel lblError;
	private JTextField textFieldNCentro;
	private JTextField textFieldNome;
	private JTextField textFieldCognome;
	private JTextField textFieldCodFisc;
	private JTextField textFieldEmail;
	private JTextField textFieldUser;
	private JPasswordField passwordField;
	private JTextField textFieldId;
	private JButton btnBack;
	private JButton btnReg;
	private Cittadini ci;
	private static final int WIDTH = 800;
	private static final int HEIGHT = 600;

	/** Costruttore della classe */
	public RegistraCittadino() {
		super("Registrazione al centro vaccinale");
		getContentPane().setBackground(new Color(50, 120, 130));
		setSize(WIDTH, HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			/**Evento che slogga l'utente una volta chiusa la finestra
			 * @param <e>, evento della chiusura della finestra
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 */
			public void windowClosing(WindowEvent e) {
				try {
					registry = LocateRegistry.getRegistry(Client.ipS, 6000);
					cii = (CIInterface) registry.lookup("MyServer");
					if (cii.logControllPort(Client.ip)) {
						cii.setLogFalse(Client.ip);
					}
				} catch (RemoteException | NotBoundException e1) {
					// TODO Auto-generated catch block
					System.out.println("error: " + e1);
				}
			}
		});
		this.setLocationRelativeTo(null);

		/** Creazione del GridBagLayout per inserire i componenti grafici */
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 70, 70, 0, 0, 30 };
		gridBagLayout.rowHeights = new int[] { 0, 20, 20, 20, 20, 0, 0 };
		gridBagLayout.columnWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 0.0 };
		gridBagLayout.rowWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Creazione del label per il nome del centro */
		lblNomCentro = new JLabel("Nome del centro:");
		lblNomCentro.setForeground(Color.BLACK);
		lblNomCentro.setFont(fMaker(12));
		getContentPane().add(lblNomCentro, gbVin(0, 0, 5, 5, 0, 0, 0, 2, 1));

		/** Creazione della textfield per il nome del centro */
		textFieldNCentro = new JTextField();
		textFieldNCentro.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldNCentro.setForeground(Color.BLACK);
		getContentPane().add(textFieldNCentro, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 0, 2, 1));
		textFieldNCentro.setColumns(10);

		/** Creazione del label per il nome */
		lblNome = new JLabel("Nome:");
		lblNome.setForeground(Color.BLACK);
		lblNome.setFont(fMaker(12));
		getContentPane().add(lblNome, gbVin(0, 0, 5, 5, 0, 0, 1, 1, 1));

		/** Creazione della textfield per il nome */
		textFieldNome = new JTextField();
		textFieldNome.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldNome.setForeground(Color.BLACK);
		textFieldNome.setColumns(10);
		getContentPane().add(textFieldNome, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 1, 1, 1));

		/** Creazione del label per il cognome */
		lblCognome = new JLabel("Cognome:");
		lblCognome.setForeground(Color.BLACK);
		lblCognome.setFont(fMaker(12));
		getContentPane().add(lblCognome, gbVin(0, 0, 5, 5, 0, 2, 1, 1, 1));

		/** Creazione della textfield per il cognome */
		textFieldCognome = new JTextField();
		textFieldCognome.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldCognome.setForeground(Color.BLACK);
		textFieldCognome.setColumns(10);
		getContentPane().add(textFieldCognome, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 3, 1, 1, 1));

		/** Creazione del label per il codice fiscale */
		lblCodFisc = new JLabel("Codice fiscale:");
		lblCodFisc.setForeground(Color.BLACK);
		lblCodFisc.setFont(fMaker(12));
		getContentPane().add(lblCodFisc, gbVin(0, 0, 5, 5, 0, 0, 2, 2, 1));

		/** Creazione della textfield per il codice fiscale */
		textFieldCodFisc = new JTextField();
		textFieldCodFisc.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldCodFisc.setForeground(Color.BLACK);
		textFieldCodFisc.setDocument(new JTextFieldLimit(16));
		textFieldCodFisc.setColumns(10);
		getContentPane().add(textFieldCodFisc, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 2, 2, 1));

		/** Creazione del label per l'email */
		lblEmail = new JLabel("Indirizzo di posta elettronica:");
		lblEmail.setForeground(Color.BLACK);
		lblEmail.setFont(fMaker(12));
		getContentPane().add(lblEmail, gbVin(0, 0, 5, 5, 0, 0, 3, 2, 1));

		/** Creazione della textfield per l'email */
		textFieldEmail = new JTextField();
		textFieldEmail.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldEmail.setForeground(Color.BLACK);
		textFieldEmail.setColumns(10);
		getContentPane().add(textFieldEmail, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 3, 2, 1));

		/** creazione del label per lo User Id */
		lblUser = new JLabel("User Id:");
		lblUser.setForeground(Color.BLACK);
		lblUser.setFont(fMaker(12));
		getContentPane().add(lblUser, gbVin(0, 0, 5, 5, 0, 0, 4, 1, 1));

		/** Creazione della textfield per lo User Id */
		textFieldUser = new JTextField();
		textFieldUser.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldUser.setForeground(Color.BLACK);
		textFieldUser.setColumns(10);
		getContentPane().add(textFieldUser, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 4, 1, 1));

		/** Creazione del label per la password */
		lblPassword = new JLabel("Password:");
		lblPassword.setForeground(Color.BLACK);
		lblPassword.setFont(fMaker(12));
		getContentPane().add(lblPassword, gbVin(0, 0, 5, 5, 0, 2, 4, 1, 1));

		/** Creazione del campo della password */
		passwordField = new JPasswordField();
		passwordField.setHorizontalAlignment(SwingConstants.CENTER);
		passwordField.setForeground(Color.BLACK);
		getContentPane().add(passwordField, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 3, 4, 1, 1));

		/** Creazione del label per l'Id */
		lblId = new JLabel("Id univoco:");
		lblId.setForeground(Color.BLACK);
		lblId.setFont(fMaker(12));
		getContentPane().add(lblId, gbVin(0, 0, 5, 5, 0, 0, 5, 2, 1));

		/** Creazione della textfield per l'Id */
		textFieldId = new JTextField();
		textFieldId.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldId.setForeground(Color.BLACK);
		textFieldId.setDocument(new JTextFieldLimit(5));
		textFieldId.setColumns(10);
		getContentPane().add(textFieldId, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 5, 2, 1));
		textFieldId.addKeyListener(new KeyAdapter() {
			/** Metodo per la digitazione di soli numeri per l'Id 
			 * @param <evt>, carattere inserito
			 */
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione del bottone per tornare alla schermata precedente */
		btnBack = new JButton("Torna indietro");
		btnBack.setBackground(Color.LIGHT_GRAY);
		btnBack.setForeground(Color.BLACK);
		btnBack.setFont(fMaker(12));
		getContentPane().add(btnBack, gbVin(0, 0, 0, 5, 0, 0, 6, 1, 1));
		btnBack.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di Cittadini e chiude la finestra di RegistraCittadino
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				ci = new Cittadini();
				ci.setVisible(true);
				dispose();
			}
		});

		/** Creazione del bottone per registrare */
		btnReg = new JButton("Effettua registrazione");
		btnReg.setBackground(Color.LIGHT_GRAY);
		btnReg.setForeground(Color.BLACK);
		btnReg.setFont(fMaker(12));
		getContentPane().add(btnReg, gbVin(0, 0, 0, 5, 0, 1, 6, 2, 1));
		btnReg.addActionListener(new ActionListener() {
			@Override
			/** Evento che registra un cittadino nel database se tutti i controlli hanno esito positivo 
			 * @param <e>, evento click del bottone
			 *@throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 * @throws <NumberFormatException>, l'Id fornito non corrisponde a quello inserito
			 */
			public void actionPerformed(ActionEvent e) {
				if (textControl())
					lblError.setText("Campi mancanti");
				else {
					try {
						registry = LocateRegistry.getRegistry(Client.ipS, 6000);
						cii = (CIInterface) registry.lookup("MyServer");
						if (cii.controllNomeCentroDB(textFieldNCentro)) {
							if (cii.controllVaccinatoDB(textFieldCodFisc, textFieldId)) {
								if (!cii.controllCittDB(textFieldCodFisc, textFieldId, textFieldCognome,
										textFieldNome)) {
									if (isValidEmailAddress(textFieldEmail.getText())) {
										if (!cii.controllUserIdDB(textFieldUser)) {
											if (passwordControll()) {
												cii.insertIntoCit(textFieldUser, textFieldId, textFieldCodFisc,
														textFieldNome, textFieldCognome, textFieldEmail, passwordField);
												setZero();
												lblError.setText(" ");
												if (lblError.getText() == " ")
													JOptionPane.showMessageDialog(null, "Registrazione effettuata", "",
															JOptionPane.INFORMATION_MESSAGE);
											} else
												lblError.setText("Password non valida. Inserire almeno 8 caratteri");
										} else
											lblError.setText("User Id già in uso");
									} else
										lblError.setText("Email non valida");

								} else
									lblError.setText("Cittadino già registrato");
							} else
								lblError.setText("Nessun vaccinato con queste variabili in questo centro vaccinale");
						} else
							lblError.setText("Centro Vaccinale inesistente");
					} catch (NumberFormatException | RemoteException | NotBoundException e1) {
						lblError.setText("Id vaccinato inesistente");
						System.out.println("error: " + e1);
					}
				}
			}
		});

		/** Creazione del label per i messaggi di errore */
		lblError = new JLabel("");
		lblError.setForeground(new Color(204, 0, 0));
		lblError.setFont(fMaker(12));
		getContentPane().add(lblError, gbVin(0, 0, 0, 5, 0, 3, 6, 1, 1));
	}

	/** Metodo per la verifica di tutti i campi non vuoti
	 * @return true, se esiste almeno un campo vuoto
	 * @return false, se tutti i campi sono pieni
	 */
	private boolean textControl() {
		if ((textFieldNCentro.getText().length() == 0) || (textFieldNome.getText().length() == 0)
				|| (textFieldCognome.getText().length() == 0) || (textFieldCodFisc.getText().length() == 0)
				|| (textFieldEmail.getText().length() == 0) || (textFieldUser.getText().length() == 0)
				|| (passwordField.getPassword().toString().length() == 0) || (textFieldId.getText().length() == 0)) {
			return true;
		}
		return false;
	}

	/** Metodo per il controllo di una password di almeno 8 caratteri
	 * @return true, se la lunghezza della password è maggiore o uguale a 8
	 * @return false, se la lunghezza della password è minore di 8
	 */
	private boolean passwordControll() {
		if (passwordField.getPassword().length >= 8)
			return true;
		return false;
	}

	/** Metodo per la verifica di una mail valida
	 * @return m, ritorna un booleano che, se è vero, allora la mail è valida (cioè
	 *         che rispetta il tipico formato), altrimenti non è valida
	 */
	private boolean isValidEmailAddress(String email) {
		String ePattern = "^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$";
		Pattern p = Pattern.compile(ePattern);
		Matcher m = p.matcher(email);
		return m.matches();
	}

	/** Metodo privato per settare tutti i campi vuoti dopo l'invio */
	private void setZero() {
		textFieldNCentro.setText("");
		textFieldNome.setText("");
		textFieldCognome.setText("");
		textFieldCodFisc.setText("");
		textFieldEmail.setText("");
		textFieldUser.setText("");
		textFieldId.setText("");
		passwordField.setText("");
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
}