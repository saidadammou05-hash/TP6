package Partie2;

public class Client {
	public int Numero;
	public String Nom;
	
	
	public Client(int Numero ,String Nom) {
		this.Numero = Numero;
		this.Nom = Nom;
		
	}
	public String toString() {
		 return Numero+ "-"   +Nom ;
	 }

}
