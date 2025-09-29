package Utility;

import java.rmi.*;

import javax.swing.DefaultListModel;
import javax.swing.JCheckBox;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import CentriVaccinali.CentriVaccinali;
import Cittadini.Cittadini;

public interface CIInterface extends Remote {
	boolean controllNomeCentroDB(String str) throws RemoteException;

	boolean controllNomeCentroDB(JTextField textFieldNCentro) throws RemoteException;

	boolean controllVaccinatoDB(JTextField textFieldCodFisc, JTextField textFieldId) throws RemoteException;

	boolean controllCittDB(JTextField textFieldCodFisc, JTextField textFieldId, JTextField textFieldCognome,
			JTextField textFieldNome) throws RemoteException;

	boolean controllUserIdDB(JTextField textFieldUser) throws RemoteException;

	boolean logControllPort(long port) throws RemoteException;

	boolean logControllUser(JTextField textFieldName) throws RemoteException;

	DefaultListModel<String> ricercaTipCom(String str, String str2, DefaultListModel<String> l1) throws RemoteException;

	DefaultListModel<String> ricercaNome(String str, DefaultListModel<String> l1) throws RemoteException;

	String infDB(String str) throws RemoteException;

	String printEvt(String str) throws RemoteException;

	int numS() throws RemoteException;

	int mediaS() throws RemoteException;

	void setLogFalse(long ip) throws RemoteException;

	void setLogTrue(long port, JTextField textFieldName, JPasswordField passwordField) throws RemoteException;

	void insertIntoCit(JTextField textFieldUser, JTextField textFieldId, JTextField textFieldCodFisc,
			JTextField textFieldNome, JTextField textFieldCognome, JTextField textFieldEmail,
			JPasswordField passwordField) throws RemoteException;

	void insertEvent(JCheckBox chkbox, JTextField txtsev, JTextArea textFieldopmdt, long port) throws RemoteException;
}
