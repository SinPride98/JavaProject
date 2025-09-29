package Utility;

import java.io.Serializable;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.RemoteServer;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

import CentriVaccinali.CentriVaccinali;
import Cittadini.Cittadini;
import Cittadini.Client;

public class Server extends UnicastRemoteObject implements CVInterface, CIInterface, Serializable {

	private static final long serialVersionUID = 1L;
	private String jdbcURL = "jdbc:postgresql://localhost:5432/SistemaEventiAvversi";
	private String username = "postgres";
	private String passwors = "admin";

	public Server() throws RemoteException {
		super();
	}

	public static void main(String[] args) {
		try {
			System.setProperty("java.rmi.server.hostname", "192.168.1.58");
			Registry registry = LocateRegistry.createRegistry(6000);
			registry.bind("MyServer", new Server());
			System.out.println("Server pronto con ip 192.168.1.58");
		} catch (Exception e) {
			System.err.println("Eccezione del Server: " + e.toString());
		}
	}

	/**Metodi CVInterface*/

	@Override
	/**Metodo per verificare se un centro vaccinale e' gia' stato inserito
	 * @param bg, un buttongroup per ottenere il qualificatore selezionato
	 * @param texFieldNome, un JTextField per ottenere il nome della via 
	 * @param texFieldNumCivico, un JTextField per ottenere il munero civico
	 * @param textFieldNomCentro, un JTextField per ottenere il nome del centro inserito
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean controllDB(ButtonGroup bg, JTextField textFieldNome, JTextField textFieldNumCivico,
			JTextField textFieldNomCentro) throws RemoteException {
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected: controllDB");
			String sql = "SELECT nomecentro,indirizzo FROM centrivaccinali";
			ResultSet rs = stmt.executeQuery(sql);
			String Ind = setInd(bg, textFieldNome, textFieldNumCivico);
			while (rs.next()) {
				String nomecentro = rs.getString("nomecentro");
				String indirizzo = rs.getString("indirizzo");
				if (nomecentro.toLowerCase().equals(textFieldNomCentro.getText().toLowerCase())) {
					if (indirizzo.toLowerCase().equals(Ind.toLowerCase())) {
						con.close();
						return true;
					}
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}
	/**Metodo per creare l'indirizzo del centro
	 * @param bg, un buttongroup per ottenere il qualificatore selezionato
	 * @param texFieldNome, un JTextField per ottenere il nome della via 
	 * @param texFieldNumCivico, un JTextField per ottenere il nome del centro inserito
	 * @return ind, una stringa che contiene tutte le parti dell indirizzo
	 */	
	private String setInd(ButtonGroup bg, JTextField textFieldNome, JTextField textFieldNumCivico)
			throws RemoteException {
		String Ind = bg.getSelection().getActionCommand() + " " + textFieldNome.getText() + " "
				+ textFieldNumCivico.getText();
		return Ind;
	}

	@Override
	/**Metodo per salvare nel database il centro vaccinale
	 * @param bg, un buttongroup per ottenere il qualificatore selezionato
	 * @param texFieldNome, un JTextField per ottenere il nome della via 
	 * @param texFieldNumCivico, un JTextField per ottenere il munero civico
	 * @param textFieldNomCentro, un JTextField per ottenere il nome del centro inserito
	 * @param textFieldCap, un JTextField per ottenere il cap inserito
	 * @param textFieldComune, un JTextField per ottenere il comune inserito
	 * @param comboBox, un JComboBox per ottenere la tipologia
	 * @param textFieldSigProv, un JTextField per ottenere la sigla della provincia
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public void insertIntoCV(ButtonGroup bg, JTextField textFieldNome, JTextField textFieldNumCivico,
			JTextField textFieldNomCentro, JTextField textFieldCap, JComboBox comboBox, JTextField textFieldComune,
			JTextField textFieldSigProv) throws RemoteException {
		// TODO Auto-generated method stub
		try {
			Connection con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected: insertIntoCV");

			stmt.executeUpdate("INSERT INTO centrivaccinali(nomecentro,indirizzo,cap,tipologia,comune,siglapr) "
					+ "VALUES ('" + textFieldNomCentro.getText() + "','" + setInd(bg, textFieldNome, textFieldNumCivico)
					+ "','" + Integer.parseInt(textFieldCap.getText()) + "','" + comboBox.getSelectedItem().toString()
					+ "','" + textFieldComune.getText() + "', '" + textFieldSigProv.getText() + "')");
			con.close();

		} catch (SQLException e1) {
			System.out.println("error with database: " + e1);

		}
	}

	@Override
	/**Metodo per controllare se il centro vaccinale esiste durante l'inserimento del vaccinato
	 * @param textFieldNomCentro, un JTextField per ottenere il nome del centro inserito
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.		
	 */
	public boolean controllNomeCentroDB(JTextField textFieldNomCentro) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected: controllNomeCentroDB");
			String sql = "SELECT nomecentro FROM centrivaccinali";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String nomecentro = rs.getString("nomecentro");
				if (nomecentro.toLowerCase().equals(textFieldNomCentro.getText().toLowerCase())) {
					con.close();
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);

		}
		return false;
	}

	@Override
	/**Metodo per verificare se esiste il vaccinato 
	 * @param textFieldCodFisc, un JTextField per ottenere il codicefiscale del vaccinato inserito
	 * @param textNome, un JTextField per ottenere il nome del vaccinato inserito
	 * @param textCognome, un JTextField per ottenere il cognome del vaccinato inserito
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean controllVaccinatoDB(JTextField textFieldCodFisc, JTextField textNome, JTextField textCognome)
			throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);

			Statement stmt = con.createStatement();
			System.out.println("database connected:controllVaccinatoDB");
			String sql = "SELECT codfiscale,nome,cognome FROM vaccinati";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String codfiscale = rs.getString("codfiscale");
				String nome = rs.getString("nome");
				String cognome = rs.getString("cognome");
				if (codfiscale.toLowerCase().equals(textFieldCodFisc.getText().toLowerCase())
						&& (nome.toLowerCase().equals(textNome.getText().toLowerCase()))
						&& (cognome.toLowerCase().equals(textCognome.getText().toLowerCase()))) {
					con.close();
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}

	@Override
	/**Metodo per recuperare l'id dell'ultimo vaccinato inserito
	 * @return idVac, un tipo short per l id del vaccinato
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public short lastId() throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		short idVac = 0;
		try {
			String sql = "SELECT idvac FROM vaccinati ORDER BY idvac DESC LIMIT 1";
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			System.out.println("database connected:lastID");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				idVac = rs.getShort("idvac");

			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return idVac;
	}

	@Override
	/**Metodo per salvare nel database il vaccinato
	 * @param textFieldCodFisc, un JTextField per ottenere il codicefiscale del vaccinato inserito
	 * @param textNome, un JTextField per ottenere il nome del vaccinato inserito
	 * @param textCognome, un JTextField per ottenere il cognome del vaccinato inserito
	 * @param textFieldNomCentro, un JTextField per ottenere il nome del centro inserito
	 * @param dateChooser, un tipo Date restituito dal metodo JDateChooser.getDate()
	 * @param comboBox, un JComboBox per il tipo di vaccino somministrato
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public void insertIntoVacc(JTextField textFieldNomCentro, JTextField textNome, JTextField textCognome,
			JTextField textFieldCodFisc, Date dateChooser, JComboBox comboBox) throws RemoteException {
		// TODO Auto-generated method stub
		try {
			Connection con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected: InsertIntoVacc");
			stmt.executeUpdate(
					"INSERT INTO vaccinati(nomecentro,nome,cognome,codfiscale,datasomministrazione,vaccinosomministr) "
							+ "VALUES ('" + textFieldNomCentro.getText() + "','" + textNome.getText() + "','"
							+ textCognome.getText() + "','" + textFieldCodFisc.getText().toUpperCase() + "','"
							+ dateChooser + "', '" + comboBox.getSelectedItem().toString() + "')");
			con.close();
		} catch (SQLException e1) {
			System.out.println("error with database: " + e1);

		}

	}

	/**Metodi CIInterface*/

	@Override
	/**Metodo per verificare se esiste il vaccinato quando si va a registrare il cittadino
	 * @param textFieldCodFisc, un JTextField per ottenere il codicefiscale del cittadino inserito
	 * @param textFieldId, un JTextField per ottenere l'id del vaccinato che si registrera' come cittadino 
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean controllVaccinatoDB(JTextField textFieldCodFisc, JTextField textFieldId) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected:controllVaccinatoDB");
			String sql = "SELECT idvac,codfiscale FROM vaccinati ";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String codfiscale = rs.getString("codfiscale");
				short idVac = rs.getShort("idvac");
				if (codfiscale.toUpperCase().equals(textFieldCodFisc.getText().toUpperCase())
						&& (idVac == Short.parseShort(textFieldId.getText()))) {
					con.close();
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}

	@Override
	/**Metodo per verificare se e' gia' stato inserito il cittadino
	 * @param textFieldCodFisc, un JTextField per ottenere il codicefiscale del cittadino inserito
	 * @param textFieldId, un JTextField per ottenere l'id del vaccinato che si registrera' come cittadino
	 * @param textFieldCognome, un JTextField per ottenere il cognome del cittadino inserito
	 * @param textFieldNome, un JTextField per ottenere il nome del cittadino inserito
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean controllCittDB(JTextField textFieldCodFisc, JTextField textFieldId, JTextField textFieldCognome,
			JTextField textFieldNome) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);

			Statement stmt = con.createStatement();
			System.out.println("database connected: controllCittDB");
			String sql = "SELECT idvac,codfiscale,nome,cognome FROM cittadiniregistrati";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				short idVac = rs.getShort("idvac");
				String codfiscale = rs.getString("codfiscale");
				String nome = rs.getString("nome");
				String cognome = rs.getString("cognome");
				if (codfiscale.toLowerCase().equals(textFieldCodFisc.getText().toLowerCase())
						&& (idVac == Short.parseShort(textFieldId.getText()))
						&& (cognome.toLowerCase().equals(textFieldCognome.getText().toLowerCase()))
						&& (nome.toLowerCase().equals(textFieldNome.getText().toLowerCase()))) {
					con.close();
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}

	@Override
	/**Metodo per verificare se lo user inserito esiste
	 * @param textFieldUser, un JTextField per ottenere il nome utente del cittadino inserito
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean controllUserIdDB(JTextField textFieldUser) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);

			Statement stmt = con.createStatement();
			System.out.println("database connected: controllUserIdDB");
			String sql = "SELECT userid FROM cittadiniregistrati";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String userId = rs.getString("userid");
				if (userId.equals(textFieldUser.getText())) {
					con.close();
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}

	@Override
	/**Metodo per verificare se un utente e' loggato
	 * @param port, il numero random passato al client al momento dell'esecuzione
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean logControllPort(long port) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);

			Statement stmt = con.createStatement();
			System.out.println("database connected: logControllPort");
			String sql = "SELECT localport,login FROM cittadiniregistrati";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				long localPort = rs.getLong("localport");
				boolean log = rs.getBoolean("login");
				if ((localPort == port) && (log == true)) {
					con.close();
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}

	@Override
	/**Metodo per fare il logout dell'utente
	 * @param port, il numero random passato al client al momento dell'esecuzione
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public void setLogFalse(long port) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			System.out.println("database connected: setLogFalse");
			Statement stmt = con.createStatement();
			stmt.executeUpdate(
					"UPDATE cittadiniregistrati SET login='false',localport='0'" + " WHERE localport='" + port + "'");
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
	}

	@Override
	/**Metodo per salvare nel database il cittadino
	 * @param textFieldUser, un JTextField per ottenere il nome utente del cittadino inserito
	 * @param textFieldId, un JTextField per ottenere l'id del vaccinato che si registrera' come cittadino
	 * @param textFieldCodFisc, un JTextField per ottenere il codicefiscale del cittadino inserito
	 * @param textFieldNome, un JTextField per ottenere il nome del cittadino inserito
	 * @param textFieldCognome, un JTextField per ottenere il cognome del cittadino inserito
	 * @param textFieldEmail, un JTextField per ottenere l'email del cittadino inserito
	 * @param passwordField, un JPasswordField per ottenere la password del cittadino inserito
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public void insertIntoCit(JTextField textFieldUser, JTextField textFieldId, JTextField textFieldCodFisc,
			JTextField textFieldNome, JTextField textFieldCognome, JTextField textFieldEmail,
			JPasswordField passwordField) throws RemoteException {
		// TODO Auto-generated method stub
		try {
			Connection con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected: insertIntoCit");

			stmt.executeUpdate(
					"INSERT INTO cittadiniregistrati(userid,idvac,codfiscale,nome,cognome,email,passwordu,localport,login)"
							+ "VALUES ('" + textFieldUser.getText() + "','" + Short.parseShort(textFieldId.getText())
							+ "','" + textFieldCodFisc.getText().toUpperCase() + "','" + textFieldNome.getText() + "','"
							+ textFieldCognome.getText() + "', '" + textFieldEmail.getText() + "', '"
							+ String.valueOf(passwordField.getPassword()) + "','" + 0 + "','" + false + "')");
			con.close();
		} catch (SQLException e1) {
			System.out.println("error with database: " + e1);

		}

	}

	@Override
	/**Metodo per verificare se lo userId inserito e' loggato
	 * @param textFieldName, un JTextField per ottenere il nome utente del cittadino inserito
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean logControllUser(JTextField textFieldName) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);

			Statement stmt = con.createStatement();
			System.out.println("database connected: logControllUser");
			String sql = "SELECT userid,login FROM cittadiniregistrati";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String userId = rs.getString("userid");
				boolean log = rs.getBoolean("login");
				if (userId.equals(textFieldName.getText()) && (log == true)) {
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}

	@Override
	/**Metodo per loggare l'utente inserito
	 * @param textFieldName, un JTextField per ottenere il nome utente del cittadino inserito
	 * @param passwordField, un JPasswordField per ottenere la password del cittadino inserito
	 * @param port, il numero random passato al client al momento dell'esecuzione
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public void setLogTrue(long port, JTextField textFieldName, JPasswordField passwordField) throws RemoteException {
		// TODO Auto-generated method stub
		try {
			Connection con = DriverManager.getConnection(jdbcURL, username, passwors);
			System.out.println("database connected: setLogTrue");

			Statement stmt = con.createStatement();
			stmt.executeUpdate("UPDATE cittadiniregistrati SET login='true',localport='" + port + "'" + "WHERE userid='"
					+ textFieldName.getText() + "' AND " + "passwordu='" + String.valueOf(passwordField.getPassword())
					+ "'");
			con.close();
		} catch (SQLException e1) {
			System.out.println("error with database: " + e1);

		}
	}

	@Override
	/**Metodo per salvare un evento avverso nel database
	 * @param chkbox, un JCheckBox per ottenere il nome dell'evento selezionato
	 * @param txtsev, un JTextField per ottenere la severita'di un evento
	 * @param txtfnote, una JTextArea per ottenere le note di un evento
	 * @param port, il numero random passato al client al momento dell'esecuzione
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public void insertEvent(JCheckBox chkbox, JTextField txtsev, JTextArea txtfnote, long port) throws RemoteException {
		// TODO Auto-generated method stub
		try {
			Connection con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected: insertEvent");
			stmt.executeUpdate("INSERT INTO eventiavversi(evento,severita,note,userid)" + "VALUES ('" + chkbox.getText()
					+ "','" + Integer.parseInt(txtsev.getText()) + "','" + txtfnote.getText() + "','" + recUserId(port)
					+ "')");
			con.close();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e1);
		}

	}
	/**Metodo per recuperare l'utente che sta inserendo l'evento avverso
	 * @param port, il numero random passato al client al momento dell'esecuzione
	 * @return userId, un JTextField per ottenere il nome utente del cittadino inserito a cui associare l'evento
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	private String recUserId(long port) {
		Connection con;
		String userId = "";
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			Statement stmt = con.createStatement();
			System.out.println("database connected: recUserId");
			String sql = "SELECT userid FROM cittadiniregistrati WHERE localport='" + port + "'";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				userId = rs.getString("userid");
			}
			con.close();
			return userId;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return userId;

	}

	@Override
	/**Metodo per controllare se il centro vaccinale esiste
	 * @param str, una Stringa che verifica se il nome del centro inserito esiste
	 * @return true/false
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public boolean controllNomeCentroDB(String str) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);

			Statement stmt = con.createStatement();
			System.out.println("database connected: controllNomeCentroDB(String str)");
			String sql = "SELECT nomecentro FROM centrivaccinali";
			ResultSet rs = stmt.executeQuery(sql);

			while (rs.next()) {
				String nomecentro = rs.getString("nomecentro");
				if (nomecentro.equals(str)) {
					return true;
				}
			}
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return false;
	}

	@Override
	/**Metodo per aggiungere al DefaulListModel<String> i nomi dei centri vaccinali con tipologia e comune uguale a quelli inseriti
	 * @param str, una stringa per la ricerca del comune nei centri vaccinali
	 * @param str2, una stringa per la ricerca della tipologia nei centri vaccinali
	 * @param l1, DefaultListModel<String> per salvare all'interno i nomi dei centri vaccinali
	 * @return l1, DefaultListModel<String> con all'interno i nomi dei centri vaccinali
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public DefaultListModel<String> ricercaTipCom(String str, String str2, DefaultListModel<String> l1)
			throws RemoteException {
		// TODO Auto-generated method stub
		try {
			String nome = "";
			String tipologia = "";
			String comune = "";
			Connection con = DriverManager.getConnection(jdbcURL, username, passwors);
			String sql = "SELECT nomecentro,comune,tipologia FROM centrivaccinali";
			System.out.println("database connected: ricercaTipCom");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				nome = rs.getString("nomecentro");
				tipologia = rs.getString("tipologia");
				comune = rs.getString("comune");
				if ((tipologia.toLowerCase().equals(str2.toLowerCase()))
						&& (comune.toLowerCase().equals(str.toLowerCase()))) {
					l1.addElement(nome);
				}
			}
			stmt = con.createStatement();
			rs = stmt.executeQuery(sql);
			while (rs.next()) {
				nome = rs.getString("nomecentro");
				tipologia = rs.getString("tipologia");
				comune = rs.getString("comune");
				if (!(tipologia.toLowerCase().equals(str2.toLowerCase()))
						&& (comune.toLowerCase().equals(str.toLowerCase()))) {
					l1.addElement(nome);
				}
			}
			con.close();
			return l1;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return null;
	}

	@Override
	/**Metodo per aggiungere al DefaulListModel<String> i nomi dei centri vaccinali con lo stesso nome passato come parametro
	 * @param str, una stringa per la ricerca dei nomi dei centri vaccinali
	 * @param l1, DefaultListModel<String> per salvare all'interno i nomi dei centri vaccinali
	 * @return l1, DefaultListModel<String> con all'interno i nomi dei centri vaccinali
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public DefaultListModel<String> ricercaNome(String str, DefaultListModel<String> l1) throws RemoteException {
		try {
			String nome = "";
			Connection con = DriverManager.getConnection(jdbcURL, username, passwors);
			String sql = "SELECT nomecentro FROM centrivaccinali";
			System.out.println("database connected: ricercaNome");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				nome = rs.getString("nomecentro");
				if (nome.toLowerCase().equals(str.toLowerCase())) {
					l1.addElement(nome);
				}
			}
			stmt = con.createStatement();
			rs = stmt.executeQuery(sql);
			while (rs.next()) {
				nome = rs.getString("nomecentro");
				if (!(nome.toLowerCase().equals(str.toLowerCase()))) {
					l1.addElement(nome);
				}
			}
			con.close();
			return l1;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return null;
	}

	@Override
	/**Metodo che restituisce le informazioni riguardo il centro vaccinale passato come stringa
	 * @param str, una stringa con il nome del centro vaccinale selezionato
	 * @return inf, una stringa che restituisce le informazioni del centro vaccinale
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public String infDB(String str) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		String inf = "";
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);

			Statement stmt = con.createStatement();
			System.out.println("database connected: infDB");
			String sql = "SELECT * FROM centrivaccinali WHERE nomecentro='" + str + "'";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String nomecentro = rs.getString("nomecentro");
				String indirizzo = rs.getString("indirizzo");
				int cap = rs.getInt("cap");
				String siglapr = rs.getString("siglapr");
				String tipologia = rs.getString("tipologia");
				String com = rs.getString("comune");
				inf = nomecentro + " " + indirizzo + " " + cap + " " + siglapr + " " + tipologia + " " + com + "\n";
			}
			con.close();
			return inf;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("error with database: " + e);
		}
		return inf;
	}

	@Override
	/**Metodo per restituire tutti gli eventi avversi salvati nel centro passato come parametro
	 * @param str, una stringa con il nome del centro vaccinale selezionato
	 * @return evt, restituisce tutti le informazioni degli eventi salvati
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public String printEvt(String str) throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		String userid2 = "";
		String evt = "";
		int cont = 0;
		int i=0;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			System.out.println("database connected: printEvt");
			Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
			String sql = "SELECT eventiavversi.userid,evento,severita,note FROM eventiavversi INNER JOIN cittadiniregistrati ON eventiavversi.userid=cittadiniregistrati.userid "
					+ "INNER JOIN vaccinati on cittadiniregistrati.idvac=vaccinati.idvac AND cittadiniregistrati.codfiscale=vaccinati.codfiscale "
					+ "INNER JOIN centrivaccinali ON vaccinati.nomecentro=centrivaccinali.nomecentro "
					+ "WHERE centrivaccinali.nomecentro='" + str + "'";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String userid = rs.getString("userid");
				String note = rs.getString("note");
				int sev = rs.getInt("severita");
				String evento = rs.getString("evento");
				if (rs.next() != false) {
					userid2 = rs.getString("userid");
					rs.previous();
				}
				if (cont == 0) {
					evt = evt + " utente anonimo "+i+  ":" + " " + evento + " " + sev + " " + note + "\n";
				} else {
					if (!userid.equals(userid2)) {
						i++;
						evt = evt + " utente anonimo " + i + ":" + " " + evento + " " + sev + " " + note + "\n";
					} else {
						evt = evt + " " + evento + " " + sev + " " + note + "\n";
					}
				}
				cont++;
			}
			con.close();
			return evt;

		} catch (SQLException e) {
			System.out.println("error with database: " + e);
		}
		return evt;
	}

	@Override
	/**Metodo che restituisce il numero di tutti gli eventi avversi di tutti i centri vaccinali
	 * @return evt, tipo int con il numero di eventi totali
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public int numS() throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		int evt = 0;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			System.out.println("database connected: numS");
			Statement stmt = con.createStatement();
			String sql = "SELECT evento FROM eventiavversi";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				evt++;
			}
			con.close();
			return evt;
		} catch (SQLException e) {
			System.out.println("error with database: " + e);
		}
		return evt;
	}

	@Override
	/**Metodo che restituisce la media di tutti gli eventi avversi di tutti i centri vaccinali
	 * @return mediaSev, tipo int con il numero della media della severita' totale degli eventi
	 * @throws <SQLException>,un'eccezione che fornisce informazioni su un errore di accesso al database o altri errori.
	 */
	public int mediaS() throws RemoteException {
		// TODO Auto-generated method stub
		Connection con;
		int evt = 0;
		int sev = 0;
		int mediaSev = 0;
		try {
			con = DriverManager.getConnection(jdbcURL, username, passwors);
			System.out.println("database connected: mediaS");
			Statement stmt = con.createStatement();
			String sql = "SELECT severita FROM eventiavversi";
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				sev = sev + rs.getInt("severita");
				evt++;
			}
			mediaSev = sev / evt;
			con.close();
			return mediaSev;

		} catch (SQLException e) {
			System.out.println("error with database: " + e);
		}
		return mediaSev;
	}

}
