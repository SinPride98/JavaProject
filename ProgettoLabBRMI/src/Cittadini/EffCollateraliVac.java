/** Package contenente le classi per l'implementazione di Cittadini */
package Cittadini;

import java.awt.CheckboxGroup;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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

import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import Utility.CIInterface;
import Utility.JTextFieldLimit;

import javax.swing.JButton;
import javax.swing.JTextPane;
import java.awt.Dimension;
import javax.swing.JCheckBox;

/** Classe con la GUI per l'inserimento degli effetti collaterali post vaccinazione
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class EffCollateraliVac extends JFrame implements Serializable {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	private JLabel lblEvent;
	private JLabel lblSev;
	private JLabel lblNo;
	private JLabel lblError;
	private JTextField textFieldmdt;
	private JTextField textFieldf;
	private JTextField textFielddma;
	private JTextField textFieldl;
	private JTextField textFieldt;
	private JTextField textFieldci;
	private JButton btnBack;
	private JButton btnInvia;
	private Cittadini ci;
	private JTextArea textFieldopmdt;
	private JTextArea textFieldopf;
	private JTextArea textFieldopdma;
	private JTextArea textFieldopl;
	private JTextArea textFieldopt;
	private JTextArea textFieldopci;
	private JCheckBox chckbMdt;
	private JCheckBox chckbxF;
	private JCheckBox chckbxDma;
	private JCheckBox chckbxL;
	private JCheckBox chckbxT;
	private JCheckBox chckbxCi;
	private CIInterface cii;
	private Registry registry;
	private static final int WIDTH = 900;
	private static final int HEIGHT = 750;

	/** Costruttore della classe */
	public EffCollateraliVac() {
		super("Inserimento di effetti collaterali");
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
					cii.setLogFalse(Client.ip);

				} catch (RemoteException | NotBoundException e1) {
					// TODO Auto-generated catch block
					System.out.println("error: "+e1);
				}
			}
		});
		setSize(WIDTH, HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);

		/** Creazione del GridBagLayout per inserire i componenti grafici */
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[] { 70, 70, 0, 0 };
		gridBagLayout.rowHeights = new int[] { 20, 20, 20, 20, 20, 20, 20, 0 };
		gridBagLayout.columnWeights = new double[] { 1.0, 1.0, 1.0, 1.0 };
		gridBagLayout.rowWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0 };
		getContentPane().setLayout(gridBagLayout);

		/** Creazione del label per gli eventi */
		lblEvent = new JLabel("Evento:");
		lblEvent.setForeground(Color.BLACK);
		lblEvent.setFont(fMaker(14));
		getContentPane().add(lblEvent, gbVin(0, 0, 5, 5, 0, 0, 0, 1, 1));

		/** Creazione del label per il grado di severità */
		lblSev = new JLabel("Severita' (da 1 a 5):");
		lblSev.setForeground(Color.BLACK);
		lblSev.setFont(fMaker(15));
		getContentPane().add(lblSev, gbVin(0, 0, 5, 5, 0, 1, 0, 1, 1));

		/** Creazione del label per le note */
		lblNo = new JLabel("Note opzionali:");
		lblNo.setForeground(Color.BLACK);
		lblNo.setFont(fMaker(15));
		getContentPane().add(lblNo, gbVin(0, 0, 5, 5, 0, 2, 0, 1, 1));

		/** Creazione del checkBox per il mal di testa */
		chckbMdt = new JCheckBox("Mal di testa");
		chckbMdt.setForeground(Color.BLACK);
		chckbMdt.setFont(fMaker(12));
		getContentPane().add(chckbMdt, gbVin(0, 0, 5, 5, 0, 0, 1, 1, 1));

		/** Creazione della textfield per la severità del mal di testa */
		textFieldmdt = new JTextField();
		textFieldmdt.setDocument(new JTextFieldLimit(1));
		textFieldmdt.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldmdt.setForeground(Color.BLACK);
		textFieldmdt.setVisible(false);
		textFieldmdt.setColumns(10);
		getContentPane().add(textFieldmdt, gbVin(0, 0, 5, 5, 0, 1, 1, 1, 1));
		textFieldmdt.addKeyListener(new KeyAdapter() {
			/**Metodo per la digitazione di soli numeri 
			 * nel campo severità per il mal di testa
			 * @param <evt>, carattere inserito
			 */
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione della textfield per le note del mal di testa */
		textFieldopmdt = new JTextArea();
		textFieldopmdt.setDocument(new JTextFieldLimit(256));
		textFieldopmdt.setCaretColor(Color.BLACK);
		textFieldopmdt.setVisible(false);
		textFieldopmdt.setColumns(10);
		getContentPane().add(textFieldopmdt, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 1, 1, 1));

		/** Creazione del checkBox per la febbre */
		chckbxF = new JCheckBox("Febbre");
		chckbxF.setForeground(Color.BLACK);
		chckbxF.setFont(fMaker(12));
		getContentPane().add(chckbxF, gbVin(0, 0, 5, 5, 0, 0, 2, 1, 1));

		/** Creazione della textfield per la severità della febbre */
		textFieldf = new JTextField();
		textFieldf.setDocument(new JTextFieldLimit(1));
		textFieldf.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldf.setForeground(Color.BLACK);
		textFieldf.setVisible(false);
		getContentPane().add(textFieldf, gbVin(0, 0, 5, 5, 0, 1, 2, 1, 1));
		textFieldf.setColumns(10);
		textFieldf.addKeyListener(new KeyAdapter() {

			/** Metodo per la digitazione di soli numeri 
			 * nel campo severità per la febbre
			 * @param <evt>, carattere inserito
			 */
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione della textfield per le note della febbre */
		textFieldopf = new JTextArea();
		textFieldopf.setDocument(new JTextFieldLimit(256));
		textFieldopf.setCaretColor(Color.BLACK);
		textFieldopf.setVisible(false);
		textFieldopf.setColumns(10);
		getContentPane().add(textFieldopf, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 2, 1, 1));

		/** Creazione del checkBox per i dolori muscolari e articolari */
		chckbxDma = new JCheckBox("Dolori muscolari e articolari");
		chckbxDma.setForeground(Color.BLACK);
		chckbxDma.setFont(fMaker(12));
		getContentPane().add(chckbxDma, gbVin(0, 0, 5, 5, 0, 0, 3, 1, 1));

		/** Creazione della textfield per la severità dei dolori muscolari e articolari
		 */
		textFielddma = new JTextField();
		textFielddma.setDocument(new JTextFieldLimit(1));
		textFielddma.setHorizontalAlignment(SwingConstants.CENTER);
		textFielddma.setForeground(Color.BLACK);
		textFielddma.setVisible(false);
		textFielddma.setColumns(10);
		getContentPane().add(textFielddma, gbVin(0, 0, 5, 5, 0, 1, 3, 1, 1));
		textFielddma.addKeyListener(new KeyAdapter() {

			/** Metodo per la digitazione di soli numeri 
			 * nel campo severità per i dolori muscolari e articolari
			 * @param <evt>, carattere inserito
			 */
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione della textfield per le note dei dolori muscolari e articolari */
		textFieldopdma = new JTextArea();
		textFieldopdma.setDocument(new JTextFieldLimit(256));
		textFieldopdma.setCaretColor(Color.BLACK);
		textFieldopdma.setVisible(false);
		textFieldopdma.setColumns(10);
		getContentPane().add(textFieldopdma, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 3, 1, 1));

		/** Creazione del checkBox per la Linfoadenopatia */
		chckbxL = new JCheckBox("Linfoadenopatia");
		chckbxL.setForeground(Color.BLACK);
		chckbxL.setFont(fMaker(12));
		getContentPane().add(chckbxL, gbVin(0, 0, 5, 5, 0, 0, 4, 1, 1));

		/** Creazione della textfield per la severità della Linfoadenopatia */
		textFieldl = new JTextField();
		textFieldl.setDocument(new JTextFieldLimit(1));
		textFieldl.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldl.setForeground(Color.BLACK);
		textFieldl.setVisible(false);
		textFieldl.setColumns(10);
		getContentPane().add(textFieldl, gbVin(0, 0, 5, 5, 0, 1, 4, 1, 1));
		textFieldl.addKeyListener(new KeyAdapter() {

			/** Metodo per la digitazione di soli numeri
			 * nel campo severità per la Linfoadenopatia
			 * @param <evt>, carattere inserito
			 */
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione della textfield per le note della Linfoadenopatia */
		textFieldopl = new JTextArea();
		textFieldopl.setDocument(new JTextFieldLimit(256));
		textFieldopl.setCaretColor(Color.BLACK);
		textFieldopl.setVisible(false);
		textFieldopl.setColumns(10);
		getContentPane().add(textFieldopl, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 4, 1, 1));

		/** Creazione del checkBox per la Tachicardia */
		chckbxT = new JCheckBox("Tachicardia");
		chckbxT.setForeground(Color.BLACK);
		chckbxT.setFont(fMaker(12));
		getContentPane().add(chckbxT, gbVin(0, 0, 5, 5, 0, 0, 5, 1, 1));

		/** Creazione della textfield per la severità della Tachicardia */
		textFieldt = new JTextField();
		textFieldt.setDocument(new JTextFieldLimit(1));
		textFieldt.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldt.setForeground(Color.BLACK);
		textFieldt.setVisible(false);
		textFieldt.setColumns(10);
		getContentPane().add(textFieldt, gbVin(0, 0, 5, 5, 0, 1, 5, 1, 1));
		textFieldt.addKeyListener(new KeyAdapter() {

			/** Metodo per la digitazione di soli numeri
			 * nel campo severità per la Tachicardia
			 * @param <evt>, carattere inserito
			 */
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione della textfield per le note della Tachicardia */
		textFieldopt = new JTextArea();
		textFieldopt.setDocument(new JTextFieldLimit(256));
		textFieldopt.setCaretColor(Color.BLACK);
		textFieldopt.setVisible(false);
		textFieldopt.setColumns(10);
		getContentPane().add(textFieldopt, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 5, 1, 1));

		/** Creazione del checkBox per la Crisi ipertensiva */
		chckbxCi = new JCheckBox("Crisi ipertensiva");
		chckbxCi.setForeground(Color.BLACK);
		chckbxCi.setFont(fMaker(12));
		getContentPane().add(chckbxCi, gbVin(0, 0, 5, 5, 0, 0, 6, 1, 1));

		/** Creazione della textfield per la severità della Crisi ipertensiva */
		textFieldci = new JTextField();
		textFieldci.setDocument(new JTextFieldLimit(1));
		textFieldci.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldci.setForeground(Color.BLACK);
		textFieldci.setVisible(false);
		textFieldci.setColumns(10);
		getContentPane().add(textFieldci, gbVin(0, 0, 5, 5, 0, 1, 6, 1, 1));
		textFieldci.addKeyListener(new KeyAdapter() {

			/** Metodo per la digitazione di soli numeri 
			 * nel campo severità per la Crisi ipertensiva
			 * @param <evt>, carattere inserito
			 */
			public void keyTyped(KeyEvent evt) {
				if (!Character.isDigit(evt.getKeyChar())) {
					evt.consume();
				}
			}
		});

		/** Creazione della textfield delle note per la Crisi ipertensiva */
		textFieldopci = new JTextArea();
		textFieldopci.setDocument(new JTextFieldLimit(256));
		textFieldopci.setCaretColor(Color.BLACK);
		textFieldopci.setVisible(false);
		textFieldopci.setColumns(10);
		getContentPane().add(textFieldopci, gbVin(0, 0, 5, 5, GridBagConstraints.HORIZONTAL, 2, 6, 1, 1));

		/** Creazione del bottone per tornare alla finestra precedente */
		btnBack = new JButton("Torna indietro");
		btnBack.setBackground(Color.LIGHT_GRAY);
		btnBack.setForeground(Color.BLACK);
		btnBack.setFont(fMaker(12));
		getContentPane().add(btnBack, gbVin(0, 0, 0, 5, 0, 0, 7, 1, 1));
		btnBack.addActionListener(new ActionListener() {
			@Override
			/** Evento che crea un nuovo frame di Cittadini e chiude la finestra di EffCollateraliVac
			 * @param <e>, evento click del bottone
			 */
			public void actionPerformed(ActionEvent e) {
				ci = new Cittadini();
				ci.setVisible(true);
				dispose();
			}
		});

		/** Creazione del bottone per registrare gli effetti collaterali */
		btnInvia = new JButton("Invia");
		btnInvia.setBackground(Color.LIGHT_GRAY);
		btnInvia.setForeground(Color.BLACK);
		btnInvia.setFont(fMaker(12));
		getContentPane().add(btnInvia, gbVin(0, 0, 0, 5, 0, 1, 7, 1, 1));
		btnInvia.addActionListener(new ActionListener() {
			@Override
			/** Evento che verifica quale check sono selezionate e controlla le textfield
			 * vuote. Aggiunge al database gli effetti collaterali inseriti dal cittadino associato
			 * @param <e>, evento click del bottone
			 * @throws <RemoteException>,  una serie di eccezioni relative alla comunicazione che possono verificarsi durante l'esecuzione di una chiamata al metodo remoto
			 * @throws <NotBoundException>, viene generato se si tenta di cercare o annullare l'associazione nel registro di un nome a cui non è associato alcun collegamento
			 */
			public void actionPerformed(ActionEvent e) {
				int cont = 0;
				try {
					registry = LocateRegistry.getRegistry(Client.ipS, 6000);
					cii = (CIInterface) registry.lookup("MyServer");
					if (checkControll()) {
						if (chckbMdt.isSelected()) {
							if (!textControl(textFieldmdt, textFieldopmdt)) {
								cii.insertEvent(chckbMdt, textFieldmdt, textFieldopmdt, Client.ip);
								lblError.setText("");
								cont++;
							} else
								lblError.setText("Campi mancati o valori invalidi");
						}
						if (chckbxF.isSelected()) {
							if (!textControl(textFieldf, textFieldopf)) {
								cii.insertEvent(chckbxF, textFieldf, textFieldopf, Client.ip);
								lblError.setText("");
								cont++;
							} else
								lblError.setText("Campi mancati o valori invalidi");

						}
						if (chckbxDma.isSelected()) {
							if (!textControl(textFielddma, textFieldopdma)) {
								cii.insertEvent(chckbxDma, textFielddma, textFieldopdma, Client.ip);
								lblError.setText("");
								cont++;
							} else
								lblError.setText("Campi mancati o valori invalidi");

						}
						if (chckbxL.isSelected()) {
							if (!textControl(textFieldl, textFieldopl)) {
								cii.insertEvent(chckbxL, textFieldl, textFieldopl, Client.ip);
								lblError.setText("");
								cont++;
							} else
								lblError.setText("Campi mancati o valori invalidi");

						}
						if (chckbxT.isSelected()) {
							if (!textControl(textFieldt, textFieldopt)) {
								cii.insertEvent(chckbxT, textFieldt, textFieldopt, Client.ip);
								lblError.setText("");
								cont++;
							} else
								lblError.setText("Campi mancati o valori invalidi");

						}
						if (chckbxCi.isSelected()) {
							if (!textControl(textFieldci, textFieldopci)) {
								cii.insertEvent(chckbxCi, textFieldci, textFieldopci, Client.ip);
								lblError.setText("");
								cont++;
							} else
								lblError.setText("Campi mancati o valori invalidi");
						}
						if (cont > 0)
							JOptionPane.showMessageDialog(null, "Registrazione Evento/i avvenuta con successo", "",
									JOptionPane.INFORMATION_MESSAGE);
					} else
						lblError.setText("Nessun campo selezionato");
				} catch (RemoteException | NotBoundException e2) {
					// TODO Auto-generated catch block
					System.out.println("error: "+e2);
				}
			}
		});

		/** Creazione della label per i messaggi di errore */
		lblError = new JLabel("");
		lblError.setForeground(new Color(204, 0, 0));
		lblError.setFont(fMaker(12));
		getContentPane().add(lblError, gbVin(0, 0, 0, 5, 0, 2, 7, 1, 1));

		/** Creazione di chechkItemEvent */
		chechkItemEvt checkEvent = new chechkItemEvt();

		/** Creazione di mouse handler */
		MouseHandler mouse_handler = new MouseHandler();

		/** Aggiunta di mouse handler alle textfield per gli eventi */
		textFieldmdt.addMouseListener(mouse_handler);
		textFieldf.addMouseListener(mouse_handler);
		textFielddma.addMouseListener(mouse_handler);
		textFieldl.addMouseListener(mouse_handler);
		textFieldt.addMouseListener(mouse_handler);
		textFieldci.addMouseListener(mouse_handler);

		/** Aggiunta chechkItemEvent alle checkBox per gli eventi */
		chckbxCi.addItemListener(checkEvent);
		chckbMdt.addItemListener(checkEvent);
		chckbxF.addItemListener(checkEvent);
		chckbxDma.addItemListener(checkEvent);
		chckbxL.addItemListener(checkEvent);
		chckbxT.addItemListener(checkEvent);

	}

	/** Metodo per impostare il tipo e la dimensione del carattere
	 * @param size, dimensione del carattere
	 * @return Font, il carattere in stile Arial Black e di dimensione size
	 */
	private Font fMaker(int size) {
		Font f = new Font("Arial black", Font.PLAIN, size);
		return f;
	}

	/** Classe per l'eliminazione dei caratteri all'interno della textfield
	 * selezionata con il mouse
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

	/** Classe per visualizzare le textfield della checkbox selezionata
	 * @param <e>, evento click sulla checkbox
	 * @author Michael Ranieri
	 */
	private class chechkItemEvt implements ItemListener {
		@Override
		public void itemStateChanged(ItemEvent e) {
			// TODO Auto-generated method stub
			if (e.getStateChange() == ItemEvent.SELECTED) {
				textFieldmdt.setVisible(chckbMdt.isSelected());
				textFieldopmdt.setVisible(chckbMdt.isSelected());

				textFieldf.setVisible(chckbxF.isSelected());
				textFieldopf.setVisible(chckbxF.isSelected());

				textFielddma.setVisible(chckbxDma.isSelected());
				textFieldopdma.setVisible(chckbxDma.isSelected());

				textFieldl.setVisible(chckbxL.isSelected());
				textFieldopl.setVisible(chckbxL.isSelected());

				textFieldt.setVisible(chckbxT.isSelected());
				textFieldopt.setVisible(chckbxT.isSelected());

				textFieldci.setVisible(chckbxCi.isSelected());
				textFieldopci.setVisible(chckbxCi.isSelected());

				revalidate();
				repaint();
			}
			if (e.getStateChange() == ItemEvent.DESELECTED) {
				textFieldmdt.setVisible(chckbMdt.isSelected());
				textFieldopmdt.setVisible(chckbMdt.isSelected());

				textFieldf.setVisible(chckbxF.isSelected());
				textFieldopf.setVisible(chckbxF.isSelected());

				textFielddma.setVisible(chckbxDma.isSelected());
				textFieldopdma.setVisible(chckbxDma.isSelected());

				textFieldl.setVisible(chckbxL.isSelected());
				textFieldopl.setVisible(chckbxL.isSelected());

				textFieldt.setVisible(chckbxT.isSelected());
				textFieldopt.setVisible(chckbxT.isSelected());

				textFieldci.setVisible(chckbxCi.isSelected());
				textFieldopci.setVisible(chckbxCi.isSelected());

				revalidate();
				repaint();
			}
		}

	}

	/** Metodo per la verifica di tutti i campi non vuoti
	 * @return true, se esiste almeno un campo vuoto
	 * @return false, se tutti i campi sono pieni
	 */
	private boolean checkControll() {
		if ((chckbMdt.isSelected()) || (chckbxF.isSelected()) || (chckbxDma.isSelected()) || (chckbxL.isSelected())
				|| (chckbxT.isSelected()) || (chckbxCi.isSelected())) {
			return true;
		}
		return false;
	}

	/** Metodo che controlla le textfield vuote
	 * @param txf1, la textfield di un effetto collaterale
	 * @param txf2, la textarea di un effetto collaterale
	 * @return true, se esiste almeno un campo vuoto ed è stato inserito un valore
	 *         numerico nella severità superiore a 5
	 * @return false, se tutti i campi sono pieni ed è stato inserito un valore
	 *         numerico nella severità inferiore o uguale a 5
	 * @thorws <NumberFormatException>, eccezione che viene sollevata se il numero è
	 *         maggiore di 5
	 */
	private boolean textControl(JTextField txf1, JTextArea txf2) {
		try {
			if (((txf1.getText().length() == 0) || (txf2.getText().length() == 0))
					&& (Integer.valueOf(txf1.getText()) > 5)) {
				return true;
			}
		} catch (NumberFormatException e) {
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
}