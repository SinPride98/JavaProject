/** Package contenente le classi per l'implementazione di Cittadini */
package Cittadini;

import java.awt.*;
import javax.swing.*;
import CentriVaccinali.RegistraCentroVaccinale;
import CentriVaccinali.RegistraVaccinato;
import Utility.CIInterface;

import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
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
import java.awt.event.ActionEvent;

/** La classe con la GUI principale dei Cittadini
 * @author Daniele Mairani
 */
public class Cittadini extends JFrame implements Serializable {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private ImageIcon img1;
	private JLabel lblimg;
	private JButton btnInfo;
	private JButton btnRegVac;
	private JButton btnEffColl;
	private CIInterface cii;
	private Registry registry;
	private JPanel panelGui1 = new JPanel();
	private JPanel panelGui2 = new JPanel();
	private boolean log;
	private InfoCentroVaccinale icv;
	private RegistraCittadino rcv;
	private EffCollateraliVac ecv;
	private NomePassword np;
	private File f;
	private static final int WIDTH = 800;
	private static final int HEIGHT = 650;

	/** Costruttore della classe */
	public Cittadini() {
		super("Cittadini");
		createMenu();
		gui();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
	}

	/** Costruttore della GUI */
	public void gui() {

		/** Creazione del GridBagLayout per inserire i componenti grafici */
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
					System.out.println("error: "+e1);
				}
			}
		});
		setSize(WIDTH, HEIGHT);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 70 };
		gridBagLayout.rowHeights = new int[] { 200, 10, 10, 10 };
		gridBagLayout.columnWeights = new double[] { 1.0 };
		gridBagLayout.rowWeights = new double[] { 1.0, 1.0, 1.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Inserimento dell'immagine */
		img1 = new ImageIcon(getClass().getResource("/Resources/centro.png"));
		lblimg = new JLabel("");
		lblimg.setIcon(img1);
		lblimg.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(lblimg, gbVin(0, 0, 5, 0, 0, 0, 0, 1, 1));

		/** Creazione del bottone delle informazioni */
		btnInfo = new JButton("Informazioni sui centri vaccinali");
		btnInfo.setFont(fMaker(15));
		btnInfo.setForeground(Color.BLACK);
		btnInfo.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnInfo, gbVin(0, 0, 5, 0, GridBagConstraints.CENTER, 0, 1, 1, 1));
		btnInfo.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di InfoCentroVaccinale e chiude la finestra di Cittadini
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				icv = new InfoCentroVaccinale();
				icv.setVisible(true);
				dispose();
			}
		});

		/** Creazione del bottone per la registrazione del cittadino */
		btnRegVac = new JButton("Registrazione al centro vaccinale");
		btnRegVac.setFont(fMaker(15));
		btnRegVac.setForeground(Color.BLACK);
		btnRegVac.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnRegVac, gbVin(0, 0, 5, 0, GridBagConstraints.CENTER, 0, 2, 1, 1));
		btnRegVac.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di RegistraCittadino e chiude la finestra di Cittadini 
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				rcv = new RegistraCittadino();
				rcv.setVisible(true);
				dispose();
			}
		});

		/** Creazione del bottone degli effetti collaterali */
		btnEffColl = new JButton("Inserimento di effetti collaterali");
		btnEffColl.setFont(fMaker(15));
		btnEffColl.setForeground(Color.BLACK);
		btnEffColl.setBackground(Color.LIGHT_GRAY);
		getContentPane().add(btnEffColl, gbVin(0, 0, 5, 0, GridBagConstraints.CENTER, 0, 3, 1, 1));
		btnEffColl.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di EffCollateraliVac e chiude la finestra di Cittadini.
			 * La finestra viene aperta se viene prima effettuato il login, controllato tramite accesso al database
			 * @param <e>, evento click del bottone
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 */
			public void actionPerformed(ActionEvent e) {
				try {
					registry = LocateRegistry.getRegistry(Client.ipS, 6000);

					cii = (CIInterface) registry.lookup("MyServer");
					if (cii.logControllPort(Client.ip)) {
						ecv = new EffCollateraliVac();
						ecv.setVisible(true);
						dispose();
					} else {
						JOptionPane.showMessageDialog(null, "Devi prima fare il login", "",
								JOptionPane.WARNING_MESSAGE);
					}
				} catch (RemoteException | NotBoundException e1) {
					// TODO Auto-generated catch block
					System.out.println("error: "+e1);
				}
			}
		});
	}

	/** Creazione del menu */
	private void createMenu() {
		/** Creazione del menù item per il login */
		JMenuItem loginItem = new JMenuItem("Login");
		loginItem.setForeground(Color.BLACK);
		loginItem.setFont(fMaker(12));
		loginItem.setMnemonic('o');
		loginItem.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea una finestra per il login */
			public void actionPerformed(ActionEvent event) {
				np = new NomePassword();
				np.setVisible(true);
			}
		});

		/** Creazione del menù item per il logout */
		JMenuItem logoutItem = new JMenuItem("Logout");
		logoutItem.setForeground(Color.BLACK);
		logoutItem.setFont(fMaker(12));
		logoutItem.setMnemonic('u');
		logoutItem.addActionListener(new ActionListener() {
			@Override
			/** Evento che slogga l'utente
			 * @param <e>, evento click del logout
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 */
			public void actionPerformed(ActionEvent e) {
				try {
					registry = LocateRegistry.getRegistry(Client.ipS, 6000);

					cii = (CIInterface) registry.lookup("MyServer");
					if (cii.logControllPort(Client.ip)) {
						cii.setLogFalse(Client.ip);
						JOptionPane.showMessageDialog(null, "Hai fatto il log-out", "",
								JOptionPane.INFORMATION_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(null, "Non hai ancora fatto il login", "",
								JOptionPane.WARNING_MESSAGE);
					}
				} catch (RemoteException | NotBoundException e1) {
					// TODO Auto-generated catch block
					System.out.println("error: "+e1);
				}

			}
		});

		/** Aggiunta al menù del login, logout e delle caratteristiche grafiche */
		JMenu fileMenu = new JMenu("Area riservata");
		fileMenu.setForeground(Color.BLACK);
		fileMenu.setFont(fMaker(12));
		fileMenu.setMnemonic('F');
		fileMenu.add(loginItem);
		fileMenu.add(logoutItem);

		/** Creazione menù bar */
		JMenuBar bar = new JMenuBar();
		setJMenuBar(bar);
		bar.add(fileMenu);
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