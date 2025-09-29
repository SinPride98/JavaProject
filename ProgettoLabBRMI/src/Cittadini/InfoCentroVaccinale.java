/** Package contenente le classi per l'implementazione di Cittadini */
package Cittadini;

import java.awt.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Utility.CIInterface;

import javax.swing.JTextArea;
import java.awt.event.ContainerAdapter;
import java.awt.event.ContainerEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.io.FileNotFoundException;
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
import java.util.ArrayList;
import java.util.EventListener;
import javax.swing.JList;

/** Classe con la GUI che serve a visualizzare le informazioni dei Centri vaccinali
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class InfoCentroVaccinale extends JFrame implements Serializable {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private JLabel lblError;
	private JLabel lblResource;
	private JPanel panel;
	private JButton btnBack;
	private JButton btnRicerca;
	private JComboBox comboBox;
	private Cittadini ci;
	private JList<String> Jlist;
	private JTextArea textAreaPanel;
	private JTextField textFieldNome;
	private JTextField textFieldComune;
	private JComboBox comboBoxTip;
	private JScrollPane scrollableTextArea;
	private JScrollPane scrollableJlist;
	private DefaultListModel<String> l1 = new DefaultListModel<>();
	private CIInterface cii;
	private Registry registry;
	private static final int WIDTH = 950;
	private static final int HEIGHT = 550;

	/** Costruttore della classe */
	public InfoCentroVaccinale() {
		super("Informazioni sui centri vaccinali");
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
		setSize(WIDTH, HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);

		/** Creazione del GridBagLayout per inserire i componenti grafici */
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 15, 40, 40, 40, 10 };
		gridBagLayout.rowHeights = new int[] { 0, 20, 0, 20, 0 };
		gridBagLayout.columnWeights = new double[] { 0.0, 1.0, 1.2, 1.5, 0.0 };
		gridBagLayout.rowWeights = new double[] { 1.0, 1.0, 0.0, 1.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Creazione del label per il tipo di ricerca */
		lblResource = new JLabel("Seleziona il tipo di ricerca:");
		lblResource.setForeground(Color.BLACK);
		lblResource.setFont(fMaker(12));
		getContentPane().add(lblResource, gbVin(0, 0, 5, 5, 0, 1, 0, 1, 1, GridBagConstraints.CENTER));

		/** Creazione della comboBox per il metodo di ricerca */
		comboBox = new JComboBox();
		comboBox.setForeground(Color.BLACK);
		comboBox.addItem("Nome");
		comboBox.addItem("Comune e Tipologia");
		comboBox.setSelectedIndex(-1);
		comboBox.setFont(fMaker(12));
		getContentPane().add(comboBox, gbVin(0, 0, 5, 5, 0, 2, 0, 1, 1, GridBagConstraints.CENTER));
		comboBox.addItemListener(new ItemListener() {
			@Override
			/** Evento per la scelta della tipologia di ricerca: per nome o per comune e tipologia
			 * @param <e>, evento sulla scelta tra nome / comune e tipologia
			 */
			public void itemStateChanged(ItemEvent e) {
				// TODO Auto-generated method stub
				if (e.getStateChange() == ItemEvent.SELECTED) {
					textFieldNome.setVisible("Nome".equals(comboBox.getSelectedItem()));
					textFieldComune.setVisible("Comune e Tipologia".equals(comboBox.getSelectedItem()));
					comboBoxTip.setVisible("Comune e Tipologia".equals(comboBox.getSelectedItem()));
					btnRicerca.setVisible(true);
					revalidate();
					repaint();
				}
			}
		});

		/** Creazione della textfield per il nome */
		textFieldNome = new JTextField();
		textFieldNome.setText("Inserisci il nome del centro");
		textFieldNome.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldNome.setForeground(Color.BLACK);
		textFieldNome.setVisible(false);
		textFieldNome.setColumns(10);
		getContentPane().add(textFieldNome,
				gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 1, 1, 1, GridBagConstraints.CENTER));

		/** Creazione della textField per il comune */
		textFieldComune = new JTextField();
		textFieldComune.setForeground(Color.BLACK);
		textFieldComune.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldComune.setText("Inserisci il comune del centro");
		textFieldComune.setVisible(false);
		textFieldComune.setColumns(10);
		getContentPane().add(textFieldComune,
				gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 1, 1, 1, GridBagConstraints.CENTER));

		/** Creazione della textfield per la tipologia */
		comboBoxTip = new JComboBox();
		comboBoxTip.setModel(new DefaultComboBoxModel(new String[] { "Ospedaliero", "Aziendale", "Hub" }));
		comboBoxTip.setFont(fMaker(12));
		comboBoxTip.setForeground(Color.BLACK);
		comboBoxTip.setVisible(false);
		getContentPane().add(comboBoxTip,
				gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 3, 1, 1, 1, GridBagConstraints.CENTER));

		/** Creazione del bottone di ricerca */
		btnRicerca = new JButton("Cerca");
		btnRicerca.setFont(fMaker(12));
		btnRicerca.setForeground(Color.BLACK);
		btnRicerca.setBackground(Color.LIGHT_GRAY);
		btnRicerca.setVisible(false);
		getContentPane().add(btnRicerca, gbVin(0, 0, 5, 5, 0, 2, 2, 1, 1, GridBagConstraints.CENTER));
		btnRicerca.addActionListener(new ActionListener() {
			@Override
			/** Evento di tipo actionListner che premendo il tasto invio attiva il metodo di
			 * ricerca per nome o tipologia e comune tra i centri
			 * @param <e>, cioè il click che attiva il bottone
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 */
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				l1.removeAllElements();
				try {
					registry = LocateRegistry.getRegistry(Client.ipS, 6000);

					cii = (CIInterface) registry.lookup("MyServer");
					if (comboBox.getSelectedItem().toString().equals("Nome")) {
						if ((textFieldNome.getText().length() != 0)) {

							Jlist.setModel((cii.ricercaNome(textFieldNome.getText(), l1)));
							lblError.setText("");
						} else
							lblError.setText("Campo o Campi Mancante/i");
					}
					if (comboBox.getSelectedItem().toString().equals("Comune e Tipologia")) {
						if ((textFieldComune.getText().length() != 0)) {

							Jlist.setModel((cii.ricercaTipCom(textFieldComune.getText(),
									comboBoxTip.getSelectedItem().toString(), l1)));
							lblError.setText("");
						} else
							lblError.setText("Campo o Campi Mancante/i");
					}
				} catch (RemoteException | NotBoundException e1) {
					// TODO Auto-generated catch block
					System.out.println("error: " + e1);
				}
			}

		});

		/** Creazione del panel */
		panel = new JPanel();
		panel.setBackground(Color.WHITE);
		getContentPane().add(panel,
				gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 1, 3, 3, 1, GridBagConstraints.CENTER));

		/** Creazione del GridBagLayout associato al pannel */
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[] { 0, 105, 114, 118, 91 };
		gbl_panel.rowHeights = new int[] { (WIDTH / 3) / 6, 0, (WIDTH / 3) / 6, (WIDTH / 3) / 6, (WIDTH / 3) / 6,
				(WIDTH / 3) / 6, (WIDTH / 3) / 6 };
		gbl_panel.columnWeights = new double[] { 1.0, 0.0, 0.0, 0.0, 0.0 };
		gbl_panel.rowWeights = new double[] { 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
		panel.setLayout(gbl_panel);

		/** Creazione della JList e aggiunta di scrollPane alla Jlist */
		Jlist = new JList();
		scrollableJlist = new JScrollPane(Jlist);
		scrollableJlist.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		Jlist.setForeground(Color.BLACK);
		DefaultListCellRenderer renderer = (DefaultListCellRenderer) Jlist.getCellRenderer();
		renderer.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(scrollableJlist, gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 0, 0, 1, 7, GridBagConstraints.CENTER));
		Jlist.addListSelectionListener(new ListSelectionListener() {
			@Override
			/** Evento che selezionato un elemento della JList a sinistra fa apparire nella textArea a destra 
			 * le informazioni riguardanti l'elemento selezionato
			 * @param e, elemento da selezionare
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 * @throws <NullPointerException>, uso illegale null dell'oggetto
			 */
			public void valueChanged(ListSelectionEvent e) {
				// TODO Auto-generated method stub
				textAreaPanel.setText("");
				lblError.setText("");
				try {
					registry = LocateRegistry.getRegistry(Client.ipS, 6000);
					cii = (CIInterface) registry.lookup("MyServer");
					if (!e.getValueIsAdjusting()) {
						String str = Jlist.getSelectedValue().toString();
						if (cii.controllNomeCentroDB(str)) {
							textAreaPanel.append("Informazioni del centro: " + "\n");
							textAreaPanel.append(cii.infDB(str));
							textAreaPanel.append("\n" + "Prospetto riassuntivo degli eventi avversi: " + "\n");
							textAreaPanel.append(cii.printEvt(str) + "\n");
							textAreaPanel.append("numero di segnalazioni totale di tutti i centri vaccinali: " + cii.numS() + "\n" + "media severita':"
									+ cii.mediaS() + "\n");
						}
					}
				} catch (NullPointerException | RemoteException | NotBoundException e1) {
					System.out.println("error: " + e1);
				}

			}
		});

		/** Creazione della textArea e aggiunta di scrollPane alla textArea */
		textAreaPanel = new JTextArea();
		scrollableTextArea = new JScrollPane(textAreaPanel);
		scrollableTextArea.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollableTextArea.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		textAreaPanel.setForeground(Color.BLACK);
		panel.add(scrollableTextArea,
				gbVin(0, 0, 5, 5, GridBagConstraints.BOTH, 1, 0, 4, 7, GridBagConstraints.CENTER));

		/** Creazione del bottone per tornare alla finestra precedente */
		btnBack = new JButton("Torna indietro");
		btnBack.setBackground(Color.LIGHT_GRAY);
		btnBack.setForeground(Color.BLACK);
		btnBack.setFont(fMaker(12));
		getContentPane().add(btnBack, gbVin(0, 0, 0, 5, 0, 1, 4, 1, 1, GridBagConstraints.WEST));
		btnBack.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un frame di tipo Cittadini e chiude la finestra di InfoCentroVaccinale
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				ci = new Cittadini();
				ci.setVisible(true);
				dispose();
			}
		});

		/** Creazione del label per i messaggi di errore */
		lblError = new JLabel("");
		lblError.setForeground(new Color(204, 0, 0));
		lblError.setFont(fMaker(12));
		getContentPane().add(lblError, gbVin(0, 0, 0, 5, 0, 3, 4, 1, 1, GridBagConstraints.CENTER));

		/** Creazione di mouse handler */
		MouseHandler mouse_handler = new MouseHandler();

		/** Aggiunta mouse handler alle textfield */
		textFieldNome.addMouseListener(mouse_handler);
		textFieldComune.addMouseListener(mouse_handler);

	}

	/** Classe per l'eliminazione dei caratteri all'interno della textfield selezionata con il mouse
	 * @param <e>, evento click sulla textfield
	 * @author Daniele Mairani
	 */
	private class MouseHandler implements MouseListener {
		public void mouseClicked(MouseEvent e) {
		}

		@Override
		public void mousePressed(MouseEvent e) {
			// TODO Auto-generated method stub
			JTextField txf = (JTextField) e.getSource();
			txf.setText("");
		}

		@Override
		public void mouseReleased(MouseEvent e) {
			// TODO Auto-generated method stub
		}

		@Override
		public void mouseEntered(MouseEvent e) {
			// TODO Auto-generated method stub
		}

		@Override
		public void mouseExited(MouseEvent e) {
			// TODO Auto-generated method stub
		}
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
		gb.anchor = anchor;
		gb.insets = new Insets(top, left, bottom, right);
		gb.gridx = gridx;
		gb.gridy = gridy;
		gb.fill = fill;
		gb.gridwidth = gridw;
		gb.gridheight = gridh;
		return gb;
	}
}