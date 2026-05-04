package Partie3;
import java.util.HashSet;
import java.util.TreeSet;

public class TestMatieres {
	public static void main (String[] args) {
		HashSet <String> matieres = new HashSet<>();
		
		matieres.add("Physique");
		matieres.add("Math");
		matieres.add("Physique");// Verifier qu'aucun doublon n'existe
		matieres.add("Anglais");
		
		System.out.println(matieres);
		
		TreeSet<String> Tree = new TreeSet<>(matieres);
		System.out.println(Tree);
	}

}
