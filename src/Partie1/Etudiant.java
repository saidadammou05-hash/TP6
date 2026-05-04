package Partie1;
import java.util.*;
public class Etudiant {
	
		 public int id;
		 public String Nom;
		 public double Moyenne;
		 
		 
		 public Etudiant (int id , String Nom, double Moyenne) {
			 this.id= id;
			 this.Nom = Nom;
			 this.Moyenne= Moyenne;
			 
		 }
		 
		 public String toString() {
			 return id+ "-" + Nom + "- moyenne" + Moyenne ;
		 }



}
