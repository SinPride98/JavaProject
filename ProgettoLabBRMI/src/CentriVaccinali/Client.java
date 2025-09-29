/** Package contenente le classi per l'implementazione di Centri Vaccinali */
package CentriVaccinali;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.RemoteServer;
import java.rmi.server.ServerNotActiveException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Random;
import java.util.Scanner;

import Utility.CVInterface;
import Utility.Server;

/** Classe per l'avvio dei client di Centri Vaccinali
 * @author Daniele Mairani
 * @author Michael Ranieri
 */
public class Client {

	/** Dichiarazione delle variabili*/
	private static final long serialVersionUID = 1L;
	public static String ips = "";

	/** Main per l'avvio dell'applicazione Centri Vaccinali*/
	public static void main(String[] args) throws MalformedURLException, RemoteException, NotBoundException, Exception {
		CVInterface server;
		System.out.println("1- Mi connetto al server: ");
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire ip server:\n");
		ips = scan.nextLine();
		Registry registry = LocateRegistry.getRegistry(ips, 6000);
		server = (CVInterface) registry.lookup("MyServer");
		System.out.println("2- connesso!");
		CentriVaccinali centrivaccinali = new CentriVaccinali();
		centrivaccinali.setVisible(true);
	}
}
