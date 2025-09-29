/** Package contenente le classi per l'implementazione di Cittadini */
package Cittadini;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.*;

import Utility.CIInterface;

import java.util.Arrays;
import java.util.LinkedList;

/** Classe con la GUI che serve a visualizzare la finestra per il login 
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class NomePassword extends JFrame implements Serializable {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private boolean log = false;
	private JLabel lblName;
	private JLabel lblpassword;
	private JTextField textFieldName;
	private JPasswordField passwordField;
	private JButton btnLogin;
	private CIInterface cii;
	private Registry registry;
	private Cittadini c;
	private static final int WIDTH = 450;
	private static final int HEIGHT = 250;

	/** Costruttore della classe */
	public NomePassword() {
		super("Login");
		setSize(WIDTH, HEIGHT);
		getContentPane().setBackground(new Color(50, 120, 130));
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
		gridBagLayout.columnWidths = new int[] { 10, 0, 10 };
		gridBagLayout.rowHeights = new int[] { 10, 10, 10 };
		gridBagLayout.columnWeights = new double[] { 1.0, 1.0, 0.0 };
		gridBagLayout.rowWeights = new double[] { 1.0, 1.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Creazione della label per lo UserId */
		lblName = new JLabel("UserId:");
		lblName.setForeground(Color.BLACK);
		lblName.setFont(fMaker(12));
		getContentPane().add(lblName, gbVin(0, 0, 5, 5, 0, 0, 0, 1, 1));

		/** Creazione della textfield per lo UserId */
		textFieldName = new JTextField();
		textFieldName.setForeground(Color.BLACK);
		textFieldName.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldName.setColumns(10);
		getContentPane().add(textFieldName, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 0, 1, 1));

		/** Creazione della label per la password */
		lblpassword = new JLabel("Password:");
		lblpassword.setForeground(Color.BLACK);
		lblpassword.setFont(fMaker(12));
		getContentPane().add(lblpassword, gbVin(0, 0, 5, 5, 0, 0, 1, 1, 1));

		/** Creazione del campo per inserire la password */
		passwordField = new JPasswordField();
		passwordField.setHorizontalAlignment(SwingConstants.CENTER);
		passwordField.setForeground(Color.BLACK);
		getContentPane().add(passwordField, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 1, 1, 1));

		/** Creazione del bottone per il login */
		btnLogin = new JButton("Accedi");
		btnLogin.setBackground(Color.LIGHT_GRAY);
		btnLogin.setForeground(Color.BLACK);
		btnLogin.setFont(fMaker(12));
		getContentPane().add(btnLogin, gbVin(0, 0, 0, 5, 0, 0, 2, 3, 1));
		btnLogin.addActionListener(new ActionListener() {
			@Override
			/** Evento che controlla se il cittadino è già loggato e controlla le credenziali di accesso
			 * @param <e>, evento click del bottone
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 */
			public void actionPerformed(ActionEvent e) {
				try {
					registry = LocateRegistry.getRegistry(Client.ipS, 6000);

					cii = (CIInterface) registry.lookup("MyServer");
					if (cii.controllUserIdDB(textFieldName)) {
						if (!cii.logControllUser(textFieldName)) {
							cii.setLogTrue(Client.ip, textFieldName, passwordField);

						} else {
							JOptionPane.showMessageDialog(null, "cittadino gia' loggato", "",
									JOptionPane.INFORMATION_MESSAGE);
						}
						dispose();
					} else {
						JOptionPane.showMessageDialog(null, "Utente inesistente", "", JOptionPane.INFORMATION_MESSAGE);
					}
				} catch (RemoteException | NotBoundException e1) {
					// TODO Auto-generated catch block
					JOptionPane.showMessageDialog(null, "Nessun cittadino registrato", "", JOptionPane.WARNING_MESSAGE);
					System.out.println("error: " + e1);
				}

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