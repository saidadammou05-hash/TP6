package Partie1;
import java.util.ArrayList;
import java.util.Comparator;
public class TestArrayList {
	public static void main (String[] args) {
		
		ArrayList<Etudiant> Liste = new ArrayList<>();
		Liste.add (new Etudiant(1, "Saida", 18));
		Liste.add (new Etudiant(2, "Noura", 19));
		Liste.add (new Etudiant(3, "Khadija", 17));
		Liste.add (new Etudiant(4, "Fatima", 20));
		Liste.add (new Etudiant(5, "Ali", 14));
		
		for(Etudiant e:Liste) {
		
		System.out.println(e);
		}
		
		for (Etudiant e : Liste) {
            if (e.Nom.equals("Saida")) {
                System.out.println("Trouvé : " + e);
            }
        }
		Liste.remove(3);
		
		Liste.sort(Comparator.comparingDouble(e -> e.Moyenne));
		
		
		double max = Liste.get(0).Moyenne;
		for (Etudiant e : Liste) {
		    if (e.Moyenne > max) {
		        max = e.Moyenne;
		    }
		}
		for (Etudiant e : Liste) {
		    if (e.Moyenne == max) {
		        System.out.println(e);
		    }
		}

	}

}
