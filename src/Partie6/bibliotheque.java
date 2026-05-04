package Partie6;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;


public class bibliotheque {

	public static void main (String[] args) {
		
		ArrayList<Livre> liste = new ArrayList<>();
		HashSet <String>categories = new HashSet<>();
		HashMap <String , Livre> empruntes = new HashMap<>();
		
		
		liste.add(new Livre("112", "python","Saida",2026));
		liste.add(new Livre("223", "RiHla","Ali",2002));
		liste.add(new Livre("124", "IA","Mohamed",2025));
		liste.add(new Livre("114", "c++","Fatima",2024));
		
		categories.add("Science");
		categories.add("Informatique");
		categories.add("Art");
		
		
		empruntes.put("Khadija", liste.get(0));
		
		for(Livre l : liste) {
			if(l.titre.equalsIgnoreCase("c++")) {
				System.out.println("le Livre est trouve:" +l);
			}
		}
		
		liste.removeIf(l -> l.isbn.equals("223"));
		
		
		
	System.out.println("Afficher tous les livers disponibles");
	for(Livre l : liste) {
		System.out.println(l);
	}
		
		
	}
}
