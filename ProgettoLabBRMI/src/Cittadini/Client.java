/** Package contenente le classi per l'implementazione di Cittadini */
package Cittadini;

import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.UnknownHostException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Random;
import java.util.Scanner;

import CentriVaccinali.CentriVaccinali;
import Cittadini.Client;
import Utility.CIInterface;
import Utility.CVInterface;

/** Classe per l'avvio dei client di Cittadini
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class Client {

	/** Dichiarazione dei componenti e delle variabili */
	private static final long serialVersionUID = 1L;
	public static String ipS = "";
	private static Random rand = new Random();
	public static long ip = rand.nextLong();

	/** Main per l'avvio dell'applicazione Cittadini*/
	public static void main(String[] args) throws MalformedURLException, RemoteException, NotBoundException, UnknownHostException {
		CIInterface server;
		System.out.println("1- Mi connetto al server: ");
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire ip server:\n");
		ipS = scan.nextLine();
		Registry registry = LocateRegistry.getRegistry(ipS, 6000);
		server = (CIInterface) registry.lookup("MyServer");
		System.out.println("2- connesso!");
		Cittadini ci = new Cittadini();
		ci.setVisible(true);
	}
}
