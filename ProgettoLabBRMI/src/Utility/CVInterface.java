package Utility;

import java.rmi.*;
import java.util.Date;

import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

import CentriVaccinali.CentriVaccinali;

public interface CVInterface extends Remote {
	boolean controllDB(ButtonGroup bg, JTextField textFieldNome, JTextField textFieldNumCivico,
			JTextField textFieldNomCentro) throws RemoteException;

	boolean controllNomeCentroDB(JTextField textFieldNomCentro) throws RemoteException;

	boolean controllVaccinatoDB(JTextField textFieldCodFisc, JTextField textNome, JTextField textCognome)
			throws RemoteException;

	short lastId() throws RemoteException;

	void insertIntoVacc(JTextField textFieldNomCentro, JTextField textNome, JTextField textCognome,
			JTextField textFieldCodFisc, Date dateChooser, JComboBox comboBox) throws RemoteException;

	void insertIntoCV(ButtonGroup bg, JTextField textFieldNome, JTextField textFieldNumCivico,
			JTextField textFieldNomCentro, JTextField textFieldCap, JComboBox cb, JTextField textFieldComune,
			JTextField textFieldSigProv) throws RemoteException;
}
